package com.ulp.afinal.models;

public class Objetivo {

    private int id_objetivo;
    private String nombre;

    public Objetivo() {

    }

    public Objetivo(int id_objetivo, String nombre) {
        this.id_objetivo = id_objetivo;
        this.nombre = nombre;


    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId_objetivo() {
        return id_objetivo;
    }

    public void setId_objetivo(int id_objetivo) {
        this.id_objetivo = id_objetivo;
    }
}
