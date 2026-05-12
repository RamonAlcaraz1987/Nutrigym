package com.ulp.afinal.models;

import java.util.List;

public class TipoComidaItem {

    private int idTipoComida;
    private String nombre;
    private List<Comida> comidas;
    private int totalCalorias;

    public TipoComidaItem(int idTipoComida, String nombre, List<Comida> comidas, int totalCalorias) {
        this.idTipoComida = idTipoComida;
        this.nombre = nombre;
        this.comidas = comidas;
        this.totalCalorias = totalCalorias;
    }

    public int getIdTipoComida() { return idTipoComida; }
    public String getNombre() { return nombre; }
    public List<Comida> getComidas() { return comidas; }
    public int getTotalCalorias() { return totalCalorias; }
}