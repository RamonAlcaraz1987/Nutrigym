package com.ulp.afinal.login;

import android.app.Application;
import android.content.Intent;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.ulp.afinal.MainActivity;
import com.ulp.afinal.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegistroActivityViewModel extends AndroidViewModel {

    private MutableLiveData<String> mError;
    private MutableLiveData<String> mResultado;
    private int caloriasCalculadas = 0;

    public RegistroActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<String> getError() {
        if (mError == null) {
            mError = new MutableLiveData<String>();
        }
        return mError;
    }

    public LiveData<String> getResultado() {
        if (mResultado == null) {
            mResultado = new MutableLiveData<String>();
        }
        return mResultado;
    }

    public void calcular(int idGenero, int edad, int peso, int altura, int idNivelActividad, int idObjetivo) {
        double tmb;
        if (idGenero == 1) {
            tmb = (10 * peso) + (6.25 * altura) - (5 * edad) + 5;
        } else {
            tmb = (10 * peso) + (6.25 * altura) - (5 * edad) - 161;
        }

        double[] factores = {1.2, 1.375, 1.55, 1.725, 1.9};
        double factor = factores[idNivelActividad - 1];
        double calorias = tmb * factor;

        if (idObjetivo == 2) {
            calorias -= 500;
        } else if (idObjetivo == 3) {
            calorias += 500;
        }

        caloriasCalculadas = (int) calorias;

        double alturaEnPulgadas = (altura - 152.4) / 2.54;
        int pesoIdeal;
        if (idGenero == 1) {
            pesoIdeal = (int)(50 + 2.3 * alturaEnPulgadas);
        } else {
            pesoIdeal = (int)(45.5 + 2.3 * alturaEnPulgadas);
        }

        String textoObjetivo;
        if (idObjetivo == 1) {
            textoObjetivo = "tu estimación de calorías de mantenimiento es";
        } else if (idObjetivo == 2) {
            textoObjetivo = "para bajar de peso necesitás";
        } else {
            textoObjetivo = "para subir de peso necesitás";
        }

        String resultado = "Según tus datos, " + textoObjetivo + " " + caloriasCalculadas +
                " calorías por día. Tu peso ideal es " + pesoIdeal + " kg.";

        mResultado.setValue(resultado);
    }

    public void registrar(String nombreUsuario, String contrasena, String contrasenaConfirmar,
                          String nombre, String apellido, int idGenero, int edad,
                          int peso, int altura, int idNivelActividad, int idObjetivo) {

        if (nombreUsuario.isEmpty() || contrasena.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
            mError.setValue("Todos los campos son obligatorios");
            return;
        }

        if (!contrasena.equals(contrasenaConfirmar)) {
            mError.setValue("Las contraseñas no coinciden");
            return;
        }

        if (caloriasCalculadas == 0) {
            mError.setValue("Debes calcular primero");
            return;
        }

        ApiClient.RegistroRequest request = new ApiClient.RegistroRequest(
                nombreUsuario, contrasena, nombre, apellido,
                1, idGenero, edad, peso, altura,
                idNivelActividad, idObjetivo, caloriasCalculadas
        );

        ApiClient.AppService appService = ApiClient.getAppService();
        Call<ApiClient.RegistroResponse> call = appService.registro(request);

        call.enqueue(new Callback<ApiClient.RegistroResponse>() {
            @Override
            public void onResponse(Call<ApiClient.RegistroResponse> call, Response<ApiClient.RegistroResponse> response) {
                if (response.isSuccessful()) {
                    // Registro exitoso, ahora logueamos
                    ApiClient.AppService appService = ApiClient.getAppService();
                    Call<String> callLogin = appService.login(nombreUsuario, contrasena);

                    callLogin.enqueue(new Callback<String>() {
                        @Override
                        public void onResponse(Call<String> call, Response<String> response) {
                            if (response.isSuccessful()) {
                                String token = response.body();
                                ApiClient.guardarToken(getApplication(), token);
                                Intent intent = new Intent(getApplication(), MainActivity.class);
                                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                getApplication().startActivity(intent);
                            } else {
                                mError.setValue("Error al iniciar sesion");
                            }
                        }
                        @Override
                        public void onFailure(Call<String> call, Throwable t) {
                            mError.setValue("Error de conexion");
                            Log.d("error", t.getMessage());
                        }
                    });
                } else {
                    String errorMsg = "Error al registrar";
                    if (response.code() == 400) {
                        errorMsg = "El nombre de usuario ya está en uso";
                    }
                    mError.setValue(errorMsg);
                }
            }

            @Override
            public void onFailure(Call<ApiClient.RegistroResponse> call, Throwable t) {
                mError.setValue("Error de conexion");
                Log.d("error", t.getMessage());
            }
        });
    }
}