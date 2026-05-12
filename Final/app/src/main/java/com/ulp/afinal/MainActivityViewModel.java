package com.ulp.afinal;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.ulp.afinal.models.Usuario;
import com.ulp.afinal.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivityViewModel extends AndroidViewModel {

    private MutableLiveData<Usuario> mUsuario;
    private MutableLiveData<String> mError;
    private MutableLiveData<Boolean> mIrAPerfil;

    public MainActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Usuario> getUsuario() {
        if (mUsuario == null) {
            mUsuario = new MutableLiveData<Usuario>();
        }
        return mUsuario;
    }

    public LiveData<String> getError() {
        if (mError == null) {
            mError = new MutableLiveData<String>();
        }
        return mError;
    }

    public LiveData<Boolean> getIrAPerfil() {
        if (mIrAPerfil == null) {
            mIrAPerfil = new MutableLiveData<Boolean>();
        }
        return mIrAPerfil;
    }

    public void cargarUsuario() {
        String token = ApiClient.leerToken(getApplication());

        ApiClient.AppService appService = ApiClient.getAppService();
        Call<Usuario> call = appService.getMiPerfil("Bearer " + token);

        call.enqueue(new Callback<Usuario>() {
            @Override
            public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                if (response.isSuccessful()) {
                    Usuario usuario = response.body();
                    mUsuario.setValue(usuario);
                    if (usuario.getBandera() == 0) {
                        mIrAPerfil.setValue(true);
                    }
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
}