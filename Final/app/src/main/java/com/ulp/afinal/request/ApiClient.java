package com.ulp.afinal.request;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ulp.afinal.models.Alimento;
import com.ulp.afinal.models.Comida;
import com.ulp.afinal.models.Ejercicio;
import com.ulp.afinal.models.HistorialPeso;
import com.ulp.afinal.models.RegistroEjercicio;
import com.ulp.afinal.models.Usuario;


import java.util.List;

import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public class ApiClient {

    private static String baseUrl = "http://192.168.1.39:5130/";

    public static AppService getAppService() {
        Gson gson = new GsonBuilder()
                .setLenient()
                .setDateFormat("yyyy-MM-dd'T'HH:mm:ss")
                .create();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();

        AppService appService = retrofit.create(AppService.class);
        return appService;
    }
    public interface AppService {

        @FormUrlEncoded
        @POST("api/UsuarioApi/Login")
        Call<String> login(@Field("Usuario") String usuario, @Field("Clave") String clave);

        @FormUrlEncoded
        @POST("api/UsuarioApi/GoogleLogin")
        Call<String> googleLogin(@Field("IdToken") String idToken);

        @GET("api/UsuarioApi/me")
        Call<Usuario> getMiPerfil(@Header("Authorization") String token);

        @PUT("api/UsuarioApi/me")
        Call<Void> actualizarPerfil(@Header("Authorization") String token, @Body Usuario usuario);

        @POST("api/UsuarioApi")
        Call<RegistroResponse> registro(@Body RegistroRequest registroRequest);

        @FormUrlEncoded
        @PUT("api/UsuarioApi/cambiarContrasena")
        Call<Void> cambiarContrasena(@Header("Authorization") String token, @Field("Contrasena") String contrasena);

        @GET("api/AlimentoApi/buscar/{nombre}")
        Call<List<Alimento>> buscarAlimentos(@Header("Authorization") String token, @Path("nombre") String nombre);

        @GET("api/ComidaApi/fecha/{fecha}")
        Call<List<Comida>> getComidasPorFecha(@Header("Authorization") String token, @Path("fecha") String fecha);

        @POST("api/ComidaApi")
        Call<Void> agregarComida(@Header("Authorization") String token, @Body Comida comida);

        @DELETE("api/ComidaApi/{id}")
        Call<Void> eliminarComida(@Header("Authorization") String token, @Path("id") int id);

        @GET("api/HistorialPesoApi")
        Call<List<HistorialPeso>> getHistorialPeso(@Header("Authorization") String token);

        @GET("api/EjercicioApi/buscar/{nombre}")
        Call<List<Ejercicio>> buscarEjercicios(@Header("Authorization") String token, @Path("nombre") String nombre);

        @GET("api/EjercicioApi")
        Call<List<Ejercicio>> getEjercicios(@Header("Authorization") String token);

        @GET("api/RegistroEjercicioApi/fecha/{fecha}")
        Call<List<RegistroEjercicio>> getRegistroEjerciciosPorFecha(@Header("Authorization") String token, @Path("fecha") String fecha);

        @POST("api/RegistroEjercicioApi")
        Call<Void> agregarRegistroEjercicio(@Header("Authorization") String token, @Body RegistroEjercicio registro);

        @DELETE("api/RegistroEjercicioApi/{id}")
        Call<Void> eliminarRegistroEjercicio(@Header("Authorization") String token, @Path("id") int id);
    }

    public static void guardarToken(Context context, String token) {
        SharedPreferences sp = context.getSharedPreferences("token.xml", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("token", token);
        editor.apply();
    }

    public static String leerToken(Context context) {
        SharedPreferences sp = context.getSharedPreferences("token.xml", Context.MODE_PRIVATE);
        return sp.getString("token", null);
    }

    public static void clearToken(Context context) {
        SharedPreferences sp = context.getSharedPreferences("token.xml", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.remove("token").apply();
    }

    public static class RegistroRequest {
        public String NombreUsuario;
        public String Contrasena;
        public String Nombre;
        public String Apellido;
        public int Bandera;
        public int IdGenero;
        public int Edad;
        public int IdPeso;
        public int Altura;
        public int IdNivelActividad;
        public int IdObjetivo;
        public int CaloriasDiarias;

        public RegistroRequest(String nombreUsuario, String contrasena, String nombre, String apellido,
                               int bandera, int idGenero, int edad, int idPeso, int altura,
                               int idNivelActividad, int idObjetivo, int caloriasDiarias) {
            this.NombreUsuario = nombreUsuario;
            this.Contrasena = contrasena;
            this.Nombre = nombre;
            this.Apellido = apellido;
            this.Bandera = bandera;
            this.IdGenero = idGenero;
            this.Edad = edad;
            this.IdPeso = idPeso;
            this.Altura = altura;
            this.IdNivelActividad = idNivelActividad;
            this.IdObjetivo = idObjetivo;
            this.CaloriasDiarias = caloriasDiarias;
        }
    }

    public static class RegistroResponse {
        public String message;
        public int idUsuario;
    }
}