package com.ulp.afinal.models;

import java.util.Date;

public class RegistroEjercicio {

    private int idRegistro;
    private int idUsuario;
    private int idEjercicio;
    private int repeticiones;
    private int series;
    private float peso;
    private Date fechaRegistro;
    private Ejercicio ejercicio;

    public RegistroEjercicio() {}

    public int getIdRegistro() { return idRegistro; }
    public void setIdRegistro(int idRegistro) { this.idRegistro = idRegistro; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdEjercicio() { return idEjercicio; }
    public void setIdEjercicio(int idEjercicio) { this.idEjercicio = idEjercicio; }

    public int getRepeticiones() { return repeticiones; }
    public void setRepeticiones(int repeticiones) { this.repeticiones = repeticiones; }

    public int getSeries() { return series; }
    public void setSeries(int series) { this.series = series; }

    public float getPeso() { return peso; }
    public void setPeso(float peso) { this.peso = peso; }

    public Date getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public Ejercicio getEjercicio() { return ejercicio; }
    public void setEjercicio(Ejercicio ejercicio) { this.ejercicio = ejercicio; }

    public String getNombreEjercicio() {
        return ejercicio != null ? ejercicio.getNombre() : "";
    }

    public int getImagenResId(android.content.Context context) {
        return ejercicio != null ? ejercicio.getImagenResId(context) : 0;
    }
}