package com.ulp.afinal.ui.ejercicios;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.ulp.afinal.models.RegistroEjercicio;
import com.ulp.afinal.request.ApiClient;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EjercicioFragmentViewModel extends AndroidViewModel {

    private MutableLiveData<List<RegistroEjercicio>> mRegistros;
    private MutableLiveData<String> mError;
    private MutableLiveData<String> mFecha;
    private MutableLiveData<RegistroEjercicio> mConfirmarEliminar;
    private Calendar calendario;
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    private SimpleDateFormat sdfMostrar = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

    public EjercicioFragmentViewModel(@NonNull Application application) {
        super(application);
        mRegistros = new MutableLiveData<List<RegistroEjercicio>>();
        mError = new MutableLiveData<String>();
        mFecha = new MutableLiveData<String>();
        mConfirmarEliminar = new MutableLiveData<RegistroEjercicio>();
        calendario = Calendar.getInstance();
        mFecha.setValue(sdfMostrar.format(calendario.getTime()));
    }

    public LiveData<List<RegistroEjercicio>> getRegistros() { return mRegistros; }
    public LiveData<String> getError() { return mError; }
    public LiveData<String> getFecha() { return mFecha; }
    public LiveData<RegistroEjercicio> getConfirmarEliminar() { return mConfirmarEliminar; }

    public void diaAnterior() {
        calendario.add(Calendar.DAY_OF_MONTH, -1);
        mFecha.setValue(sdfMostrar.format(calendario.getTime()));
        cargarRegistros();
    }

    public void diaSiguiente() {
        calendario.add(Calendar.DAY_OF_MONTH, 1);
        mFecha.setValue(sdfMostrar.format(calendario.getTime()));
        cargarRegistros();
    }

    public void cambiarFecha(int year, int month, int day) {
        calendario.set(year, month, day);
        mFecha.setValue(sdfMostrar.format(calendario.getTime()));
        cargarRegistros();
    }

    public void pedirConfirmacionEliminar(RegistroEjercicio registro) {
        mConfirmarEliminar.setValue(registro);
    }

    public void cargarRegistros() {
        String token = ApiClient.leerToken(getApplication());
        String fecha = sdf.format(calendario.getTime());

        ApiClient.AppService appService = ApiClient.getAppService();
        Call<List<RegistroEjercicio>> call = appService.getRegistroEjerciciosPorFecha("Bearer " + token, fecha);

        call.enqueue(new Callback<List<RegistroEjercicio>>() {
            @Override
            public void onResponse(Call<List<RegistroEjercicio>> call, Response<List<RegistroEjercicio>> response) {
                if (response.isSuccessful()) {
                    mRegistros.setValue(response.body());
                } else {
                    mError.setValue("Error al cargar ejercicios");
                }
            }

            @Override
            public void onFailure(Call<List<RegistroEjercicio>> call, Throwable t) {
                mError.setValue("Error de conexion");
                Log.d("error", t.getMessage());
            }
        });
    }

    public void eliminarRegistro(int idRegistro) {
        String token = ApiClient.leerToken(getApplication());
        ApiClient.AppService appService = ApiClient.getAppService();
        Call<Void> call = appService.eliminarRegistroEjercicio("Bearer " + token, idRegistro);

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    cargarRegistros();
                } else {
                    mError.setValue("Error al eliminar");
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