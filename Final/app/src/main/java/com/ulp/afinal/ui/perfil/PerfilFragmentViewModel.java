package com.ulp.afinal.ui.perfil;

import android.app.Application;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.ulp.afinal.models.Usuario;
import com.ulp.afinal.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PerfilFragmentViewModel extends AndroidViewModel {

    private MutableLiveData<Usuario> mUsuario;
    private MutableLiveData<String> mError;
    private MutableLiveData<String> mResultado;
    private MutableLiveData<Boolean> mGuardadoExitoso;
    private MutableLiveData<Integer> mVisibilidadContrasena;
    private MutableLiveData<Integer> mVisibilidadCancelar;
    private int caloriasCalculadas = 0;

    public PerfilFragmentViewModel(@NonNull Application application) {
        super(application);
        mUsuario = new MutableLiveData<Usuario>();
        mError = new MutableLiveData<String>();
        mResultado = new MutableLiveData<String>();
        mGuardadoExitoso = new MutableLiveData<Boolean>();
        mVisibilidadContrasena = new MutableLiveData<Integer>();
        mVisibilidadCancelar = new MutableLiveData<Integer>();
    }

    public LiveData<Usuario> getUsuario() {
        return mUsuario;
    }

    public LiveData<String> getError() {
        return mError;
    }

    public LiveData<String> getResultado() {
        return mResultado;
    }

    public LiveData<Boolean> getGuardadoExitoso() {
        return mGuardadoExitoso;
    }

    public LiveData<Integer> getVisibilidadContrasena() {
        return mVisibilidadContrasena;
    }

    public LiveData<Integer> getVisibilidadCancelar() {
        return mVisibilidadCancelar;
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
                    if (usuario.getNombreUsuario().startsWith("google_")) {
                        mVisibilidadContrasena.setValue(View.GONE);
                    } else {
                        mVisibilidadContrasena.setValue(View.VISIBLE);
                    }
                    if (usuario.getBandera() == 1) {
                        mVisibilidadCancelar.setValue(View.VISIBLE);
                    } else {
                        mVisibilidadCancelar.setValue(View.GONE);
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

    public void guardar(String nombre, String apellido, String contrasena, String contrasenaConfirmar,
                        int idGenero, int edad, int peso, int altura, int idNivelActividad, int idObjetivo) {

        if (nombre.isEmpty() || apellido.isEmpty()) {
            mError.setValue("Nombre y apellido son obligatorios");
            return;
        }

        if (!contrasena.isEmpty() && !contrasena.equals(contrasenaConfirmar)) {
            mError.setValue("Las contraseñas no coinciden");
            return;
        }

        if (caloriasCalculadas == 0) {
            mError.setValue("Debes calcular primero");
            return;
        }
        if (peso < 1 || peso > 400) {
            mError.setValue("El peso debe estar entre 1 y 400 kg");
            return;
        }

        if(edad < 1 || edad > 100) {
            mError.setValue("La edad debe estar entre 1 y 100 años");
            return;
        }

        if( altura < 1 || altura > 300) {
            mError.setValue("La altura debe estar entre 1 y 300 cm");
            return;
        }

        Usuario usuario = mUsuario.getValue();
        usuario.setNombre(nombre);
        usuario.setApellido(apellido);
        usuario.setIdGenero(idGenero);
        usuario.setEdad(edad);
        usuario.setIdPeso(peso);
        usuario.setAltura(altura);
        usuario.setIdNivelActividad(idNivelActividad);
        usuario.setIdObjetivo(idObjetivo);
        usuario.setBandera(1);
        usuario.setCaloriasDiarias(caloriasCalculadas);

        String token = ApiClient.leerToken(getApplication());
        ApiClient.AppService appService = ApiClient.getAppService();
        Call<Void> call = appService.actualizarPerfil("Bearer " + token, usuario);

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    if (!contrasena.isEmpty()) {
                        cambiarContrasena(contrasena, token);
                    } else {
                        mGuardadoExitoso.setValue(true);
                    }
                } else {
                    mError.setValue("Error al guardar");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mError.setValue("Error de conexion");
                Log.d("error", t.getMessage());
            }
        });
    }

    private void cambiarContrasena(String contrasena, String token) {
        ApiClient.AppService appService = ApiClient.getAppService();
        Call<Void> call = appService.cambiarContrasena("Bearer " + token, contrasena);

        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    mGuardadoExitoso.setValue(true);
                } else {
                    mError.setValue("Error al cambiar contraseña");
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