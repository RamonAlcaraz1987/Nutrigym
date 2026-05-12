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

public class LoginActivityViewModel extends AndroidViewModel {

    private MutableLiveData<String> mError;
    private MutableLiveData<Boolean> mYaLogueado;

    public LoginActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<String> getError() {
        if (mError == null) {
            mError = new MutableLiveData<String>();
        }
        return mError;
    }

    public LiveData<Boolean> getYaLogueado() {
        if (mYaLogueado == null) {
            mYaLogueado = new MutableLiveData<Boolean>();
        }
        return mYaLogueado;
    }

    public void verificarSesion() {
        if (ApiClient.leerToken(getApplication()) != null) {
            mYaLogueado.setValue(true);
        }
    }

    public void logueo(String usuario, String clave) {
        if (usuario.isEmpty() || clave.isEmpty()) {
            mError.setValue("Los campos no pueden estar vacios");
            return;
        }

        ApiClient.AppService appService = ApiClient.getAppService();
        Call<String> call = appService.login(usuario, clave);

        call.enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                if (response.isSuccessful()) {
                    String token = response.body();
                    ApiClient.guardarToken(getApplication(), token);
                    Intent intent = new Intent(getApplication(), MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    getApplication().startActivity(intent);
                } else {
                    String errorMsg = "Error del servidor";
                    if (response.code() == 400) {
                        errorMsg = "Usuario o contraseña incorrectos";
                    } else if (response.code() == 401) {
                        errorMsg = "No autorizado";
                    } else if (response.code() >= 500) {
                        errorMsg = "Error interno del servidor";
                    }
                    mError.setValue(errorMsg);
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                mError.setValue("Error de conexion");
                Log.d("error", t.getMessage());
            }
        });
    }

    public void logueoConGoogle(String idToken) {
        if (idToken == null || idToken.isEmpty()) {
            mError.setValue("No se pudo obtener el token de Google");
            return;
        }

        ApiClient.AppService appService = ApiClient.getAppService();
        Call<String> call = appService.googleLogin(idToken);

        call.enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                if (response.isSuccessful()) {
                    String token = response.body();
                    ApiClient.guardarToken(getApplication(), token);
                    Intent intent = new Intent(getApplication(), MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    getApplication().startActivity(intent);
                } else {
                    mError.setValue("Error al iniciar sesion con Google");
                    Log.d("error", "codigo: " + response.code());
                    try {
                        Log.d("error", "body: " + response.errorBody().string());
                    } catch (Exception e) {
                        Log.d("error", "no se pudo leer el error");
                    }
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                mError.setValue("Error de conexion con Google");
                Log.d("error", t.getMessage());
            }
        });
    }
}