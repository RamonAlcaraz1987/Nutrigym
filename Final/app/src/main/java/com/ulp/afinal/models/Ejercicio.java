package com.ulp.afinal.models;

public class Ejercicio {

    private int idEjercicio;
    private String nombre;
    private String urlImagen;

    public Ejercicio() {}

    public int getIdEjercicio() { return idEjercicio; }
    public void setIdEjercicio(int idEjercicio) { this.idEjercicio = idEjercicio; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUrlImagen() { return urlImagen; }
    public void setUrlImagen(String urlImagen) { this.urlImagen = urlImagen; }

    public int getImagenResId(android.content.Context context) {
        return context.getResources().getIdentifier(urlImagen, "drawable", context.getPackageName());
    }
}