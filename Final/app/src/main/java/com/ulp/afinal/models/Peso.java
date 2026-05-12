package com.ulp.afinal.models;

public class Peso {

    private int id_peso;
    private int peso;


    public Peso() {

    }


    public Peso(int id_peso, int peso) {
        this.id_peso = id_peso;
        this.peso = peso;
    }


    public int getId_peso() {
        return id_peso;
    }

    public void setId_peso(int id_peso) {
        this.id_peso = id_peso;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }
}

