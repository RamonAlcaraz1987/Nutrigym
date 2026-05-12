package com.ulp.afinal.models;

public class NivelActividad {

    private int id_nivel;
    private String nombre;


    public NivelActividad(){}

    public NivelActividad(int id_nivel, String nombre) {
        this.id_nivel = id_nivel;
        this.nombre = nombre;
    }

    public int getId_nivel() {
        return id_nivel;
    }

    public void setId_nivel(int id_nivel) {
        this.id_nivel = id_nivel;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
