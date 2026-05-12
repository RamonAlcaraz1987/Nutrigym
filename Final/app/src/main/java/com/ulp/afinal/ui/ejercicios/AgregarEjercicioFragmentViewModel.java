package com.ulp.afinal.ui.ejercicios;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.ulp.afinal.models.Ejercicio;
import com.ulp.afinal.models.RegistroEjercicio;
import com.ulp.afinal.request.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AgregarEjercicioFragmentViewModel extends AndroidViewModel {

    private MutableLiveData<List<Ejercicio>> mEjercicios;
    private MutableLiveData<Ejercicio> mEjercicioSeleccionado;
    private MutableLiveData<String> mError;
    private MutableLiveData<Boolean> mAgregadoExitoso;
    private MutableLiveData<String> mTextoPeso;

    public AgregarEjercicioFragmentViewModel(@NonNull Application application) {
        super(application);
        mEjercicios = new MutableLiveData<List<Ejercicio>>();
        mEjercicioSeleccionado = new MutableLiveData<Ejercicio>();
        mError = new MutableLiveData<String>();
        mAgregadoExitoso = new MutableLiveData<Boolean>();
        mTextoPeso = new MutableLiveData<String>();
        mTextoPeso.setValue("Peso: 0 kg");
    }

    public LiveData<List<Ejercicio>> getEjercicios() { return mEjercicios; }
    public LiveData<Ejercicio> getEjercicioSeleccionado() { return mEjercicioSeleccionado; }
    public LiveData<String> getError() { return mError; }
    public LiveData<Boolean> getAgregadoExitoso() { return mAgregadoExitoso; }
    public LiveData<String> getTextoPeso() { return mTextoPeso; }

    public void buscarEjercicios(String nombre) {
        String token = ApiClient.leerToken(getApplication());
        ApiClient.AppService appService = ApiClient.getAppService();
        Call<List<Ejercicio>> call = appService.buscarEjercicios("Bearer " + token, nombre);

        call.enqueue(new Callback<List<Ejercicio>>() {
            @Override
            public void onResponse(Call<List<Ejercicio>> call, Response<List<Ejercicio>> response) {
                if (response.isSuccessful()) {
                    mEjercicios.setValue(response.body());
                }
            }

            @Override
            public void onFailure(Call<List<Ejercicio>> call, Throwable t) {
                Log.d("error", t.getMessage());
            }
        });
    }

    public void seleccionarEjercicio(Ejercicio ejercicio) {
        mEjercicioSeleccionado.setValue(ejercicio);
    }

    public void actualizarPeso(int progreso) {
        float peso = progreso * 2.5f;
        mTextoPeso.setValue("Peso: " + peso + " kg");
    }

    public void agregarRegistro(String seriesStr, String repeticionesStr, int progreso) {
        if (mEjercicioSeleccionado.getValue() == null) {
            mError.setValue("Selecciona un ejercicio primero");
            return;
        }
        if (seriesStr.isEmpty() || repeticionesStr.isEmpty()) {
            mError.setValue("Completa series y repeticiones");
            return;
        }

        int series = Integer.parseInt(seriesStr);
        int repeticiones = Integer.parseInt(repeticionesStr);
        float peso = progreso * 2.5f;

        RegistroEjercicio registro = new RegistroEjercicio();
        registro.setIdEjercicio(mEjercicioSeleccionado.getValue().getIdEjercicio());
        registro.setSeries(series);
        registro.setRepeticiones(repeticiones);
        registro.setPeso(peso);

        String token = ApiClient.leerToken(getApplication());
        ApiClient.AppService appService = ApiClient.getAppService();
        Call<Void> call = appService.agregarRegistroEjercicio("Bearer " + token, registro);

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    mAgregadoExitoso.setValue(true);
                } else {
                    mError.setValue("Error al agregar ejercicio");
                    Log.d("error", "codigo: " + response.code());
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