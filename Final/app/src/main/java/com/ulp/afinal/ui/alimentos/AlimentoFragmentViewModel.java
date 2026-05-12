package com.ulp.afinal.ui.alimentos;

import android.app.Application;
import android.graphics.Color;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.ulp.afinal.models.Comida;
import com.ulp.afinal.models.HistorialPeso;
import com.ulp.afinal.models.TipoComidaItem;
import com.ulp.afinal.models.Usuario;
import com.ulp.afinal.request.ApiClient;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AlimentoFragmentViewModel extends AndroidViewModel {

    private MutableLiveData<List<TipoComidaItem>> mTipos;
    private MutableLiveData<String> mError;
    private MutableLiveData<String> mFecha;
    private MutableLiveData<Usuario> mUsuario;
    private MutableLiveData<Integer> mTotalCalorias;
    private MutableLiveData<Integer> mTotalProteinas;
    private MutableLiveData<Integer> mTotalCarbohidratos;
    private MutableLiveData<Integer> mTotalGrasas;
    private MutableLiveData<Integer> mColorCalorias;
    private MutableLiveData<List<HistorialPeso>> mHistorialPeso;
    private MutableLiveData<Comida> mConfirmarEliminar;
    private Calendar calendario;
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    private SimpleDateFormat sdfMostrar = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

    public AlimentoFragmentViewModel(@NonNull Application application) {
        super(application);
        mTipos = new MutableLiveData<List<TipoComidaItem>>();
        mError = new MutableLiveData<String>();
        mFecha = new MutableLiveData<String>();
        mUsuario = new MutableLiveData<Usuario>();
        mTotalCalorias = new MutableLiveData<Integer>();
        mTotalProteinas = new MutableLiveData<Integer>();
        mTotalCarbohidratos = new MutableLiveData<Integer>();
        mTotalGrasas = new MutableLiveData<Integer>();
        mColorCalorias = new MutableLiveData<Integer>();
        mHistorialPeso = new MutableLiveData<List<HistorialPeso>>();
        mConfirmarEliminar = new MutableLiveData<Comida>();
        calendario = Calendar.getInstance();
        mFecha.setValue(sdfMostrar.format(calendario.getTime()));
    }

    public LiveData<List<TipoComidaItem>> getTipos() { return mTipos; }
    public LiveData<String> getError() { return mError; }
    public LiveData<String> getFecha() { return mFecha; }
    public LiveData<Usuario> getUsuario() { return mUsuario; }
    public LiveData<Integer> getTotalCalorias() { return mTotalCalorias; }
    public LiveData<Integer> getTotalProteinas() { return mTotalProteinas; }
    public LiveData<Integer> getTotalCarbohidratos() { return mTotalCarbohidratos; }
    public LiveData<Integer> getTotalGrasas() { return mTotalGrasas; }
    public LiveData<Integer> getColorCalorias() { return mColorCalorias; }
    public LiveData<List<HistorialPeso>> getHistorialPeso() { return mHistorialPeso; }
    public LiveData<Comida> getConfirmarEliminar() { return mConfirmarEliminar; }

    public void diaAnterior() {
        calendario.add(Calendar.DAY_OF_MONTH, -1);
        mFecha.setValue(sdfMostrar.format(calendario.getTime()));
        cargarComidas();
    }

    public void diaSiguiente() {
        calendario.add(Calendar.DAY_OF_MONTH, 1);
        mFecha.setValue(sdfMostrar.format(calendario.getTime()));
        cargarComidas();
    }

    public void pedirConfirmacionEliminar(Comida comida) {
        mConfirmarEliminar.setValue(comida);
    }

    public void cargarUsuario() {
        String token = ApiClient.leerToken(getApplication());
        ApiClient.AppService appService = ApiClient.getAppService();
        Call<Usuario> call = appService.getMiPerfil("Bearer " + token);

        call.enqueue(new Callback<Usuario>() {
            @Override
            public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                if (response.isSuccessful()) {
                    mUsuario.setValue(response.body());
                } else {
                    mError.setValue("Error al cargar usuario");
                }
            }

            @Override
            public void onFailure(Call<Usuario> call, Throwable t) {
                mError.setValue("Error de conexion");
                Log.d("error", t.getMessage());
            }
        });
    }

    public void cargarComidas() {
        String token = ApiClient.leerToken(getApplication());
        String fecha = sdf.format(calendario.getTime());

        ApiClient.AppService appService = ApiClient.getAppService();
        Call<List<Comida>> call = appService.getComidasPorFecha("Bearer " + token, fecha);

        call.enqueue(new Callback<List<Comida>>() {
            @Override
            public void onResponse(Call<List<Comida>> call, Response<List<Comida>> response) {
                if (response.isSuccessful()) {
                    List<Comida> comidas = response.body();

                    int totalCalorias = 0;
                    int totalProteinas = 0;
                    int totalCarbohidratos = 0;
                    int totalGrasas = 0;

                    String[] nombres = {"Desayuno", "Almuerzo", "Merienda", "Cena"};
                    List<TipoComidaItem> tipos = new ArrayList<>();

                    for (int i = 1; i <= 4; i++) {
                        List<Comida> comidasTipo = new ArrayList<>();
                        int caloriasT = 0;

                        for (Comida c : comidas) {
                            if (c.getIdTipoComida() == i) {
                                comidasTipo.add(c);
                                if (c.getAlimento() != null) {
                                    caloriasT += (c.getAlimento().getCalorias() * c.getCantidadGramos()) / 100;
                                    totalCalorias += (c.getAlimento().getCalorias() * c.getCantidadGramos()) / 100;
                                    totalProteinas += (c.getAlimento().getProteina() * c.getCantidadGramos()) / 100;
                                    totalCarbohidratos += (c.getAlimento().getCarbohidratos() * c.getCantidadGramos()) / 100;
                                    totalGrasas += (c.getAlimento().getGrasas() * c.getCantidadGramos()) / 100;
                                }
                            }
                        }
                        tipos.add(new TipoComidaItem(i, nombres[i - 1], comidasTipo, caloriasT));
                    }

                    mTipos.setValue(tipos);
                    mTotalCalorias.setValue(totalCalorias);
                    mTotalProteinas.setValue(totalProteinas);
                    mTotalCarbohidratos.setValue(totalCarbohidratos);
                    mTotalGrasas.setValue(totalGrasas);

                    Usuario usuario = mUsuario.getValue();
                    if (usuario != null && totalCalorias > usuario.getCaloriasDiarias()) {
                        mColorCalorias.setValue(Color.RED);
                    } else {
                        mColorCalorias.setValue(Color.BLACK);
                    }

                } else {
                    mError.setValue("Error al cargar comidas");
                }
            }

            @Override
            public void onFailure(Call<List<Comida>> call, Throwable t) {
                mError.setValue("Error de conexion");
                Log.d("error", t.getMessage());
            }
        });
    }

    public void eliminarComida(int idComida) {
        String token = ApiClient.leerToken(getApplication());
        ApiClient.AppService appService = ApiClient.getAppService();
        Call<Void> call = appService.eliminarComida("Bearer " + token, idComida);

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    cargarComidas();
                } else {
                    mError.setValue("Error al eliminar comida");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mError.setValue("Error de conexion");
                Log.d("error", t.getMessage());
            }
        });
    }

    public void cargarHistorialPeso() {
        String token = ApiClient.leerToken(getApplication());
        ApiClient.AppService appService = ApiClient.getAppService();
        Call<List<HistorialPeso>> call = appService.getHistorialPeso("Bearer " + token);

        call.enqueue(new Callback<List<HistorialPeso>>() {
            @Override
            public void onResponse(Call<List<HistorialPeso>> call, Response<List<HistorialPeso>> response) {
                if (response.isSuccessful()) {
                    mHistorialPeso.setValue(response.body());
                } else {
                    mError.setValue("Error al cargar historial");
                }
            }

            @Override
            public void onFailure(Call<List<HistorialPeso>> call, Throwable t) {
                mError.setValue("Error de conexion");
                Log.d("error", t.getMessage());
            }
        });
    }
}