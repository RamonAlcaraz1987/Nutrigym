package com.ulp.afinal.ui.alimentos;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.ulp.afinal.models.Alimento;
import com.ulp.afinal.models.Comida;
import com.ulp.afinal.request.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AgregarComidaFragmentViewModel extends AndroidViewModel {

    private MutableLiveData<List<Alimento>> mAlimentos;
    private MutableLiveData<Alimento> mAlimentoSeleccionado;
    private MutableLiveData<String> mError;
    private MutableLiveData<Boolean> mAgregadoExitoso;
    private MutableLiveData<String> mInfoAlimento;
    private MutableLiveData<String> mNombreTipo;
    private int idTipoComida;

    public AgregarComidaFragmentViewModel(@NonNull Application application) {
        super(application);
        mAlimentos = new MutableLiveData<List<Alimento>>();
        mAlimentoSeleccionado = new MutableLiveData<Alimento>();
        mError = new MutableLiveData<String>();
        mAgregadoExitoso = new MutableLiveData<Boolean>();
        mInfoAlimento = new MutableLiveData<String>();
        mNombreTipo = new MutableLiveData<String>();
    }

    public LiveData<List<Alimento>> getAlimentos() { return mAlimentos; }
    public LiveData<Alimento> getAlimentoSeleccionado() { return mAlimentoSeleccionado; }
    public LiveData<String> getError() { return mError; }
    public LiveData<Boolean> getAgregadoExitoso() { return mAgregadoExitoso; }
    public LiveData<String> getInfoAlimento() { return mInfoAlimento; }
    public LiveData<String> getNombreTipo() { return mNombreTipo; }

    public void recibirArgumentos(int idTipoComida, String nombreTipo) {
        this.idTipoComida = idTipoComida;
        mNombreTipo.setValue(nombreTipo);
    }

    public void buscarAlimentos(String nombre) {
        String token = ApiClient.leerToken(getApplication());
        ApiClient.AppService appService = ApiClient.getAppService();
        Call<List<Alimento>> call = appService.buscarAlimentos("Bearer " + token, nombre);

        call.enqueue(new Callback<List<Alimento>>() {
            @Override
            public void onResponse(Call<List<Alimento>> call, Response<List<Alimento>> response) {
                if (response.isSuccessful()) {
                    mAlimentos.setValue(response.body());
                } else {
                    mError.setValue("Error al buscar alimentos");
                }
            }

            @Override
            public void onFailure(Call<List<Alimento>> call, Throwable t) {
                mError.setValue("Error de conexion");
                Log.d("error", t.getMessage());
            }
        });
    }

    public void seleccionarAlimento(Alimento alimento) {
        mAlimentoSeleccionado.setValue(alimento);
    }

    public void calcularInfo(String gramosStr) {
        if (gramosStr.isEmpty()) {
            return;
        }
        Alimento alimento = mAlimentoSeleccionado.getValue();
        if (alimento == null) {
            return;
        }
        int gramos = Integer.parseInt(gramosStr);
        int calorias = (alimento.getCalorias() * gramos) / 100;
        int proteinas = (alimento.getProteina() * gramos) / 100;
        int grasas = (alimento.getGrasas() * gramos) / 100;
        int carbohidratos = (alimento.getCarbohidratos() * gramos) / 100;

        String info = "Calorías: " + calorias + " kcal | Proteínas: " + proteinas +
                "g | Grasas: " + grasas + "g | Carbohidratos: " + carbohidratos + "g";
        mInfoAlimento.setValue(info);
    }

    public void agregarComida(String gramosStr) {
        if (gramosStr.isEmpty()) {
            mError.setValue("Ingresa los gramos");
            return;
        }
        Alimento alimento = mAlimentoSeleccionado.getValue();
        if (alimento == null) {
            mError.setValue("Selecciona un alimento primero");
            return;
        }

        int gramos = Integer.parseInt(gramosStr);

        Comida comida = new Comida();
        comida.setIdAlimento(alimento.getIdAlimento());
        comida.setIdTipoComida(idTipoComida);
        comida.setCantidadGramos(gramos);

        String token = ApiClient.leerToken(getApplication());
        ApiClient.AppService appService = ApiClient.getAppService();
        Call<Void> call = appService.agregarComida("Bearer " + token, comida);

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    mAgregadoExitoso.setValue(true);
                } else {
                    mError.setValue("Error al agregar comida");
                    Log.d("error", "codigo: " + response.code());
                    try {
                        Log.d("error", "body: " + response.errorBody().string());
                    } catch (Exception e) {
                        Log.d("error", "no se pudo leer el error");
                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mError.setValue("Error de conexion");
                Log.d("error", t.getMessage());
            }
        });
    }
}