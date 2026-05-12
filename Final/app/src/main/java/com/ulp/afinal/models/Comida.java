package com.ulp.afinal.models;

import java.util.Date;

public class Comida {

    private int idComida;
    private int idUsuario;
    private int idAlimento;
    private int idTipoComida;
    private int cantidadGramos;
    private Date fechaRegistro;
    private Alimento alimento;

    public Comida() {
    }

    public int getIdComida() { return idComida; }
    public void setIdComida(int idComida) { this.idComida = idComida; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdAlimento() { return idAlimento; }
    public void setIdAlimento(int idAlimento) { this.idAlimento = idAlimento; }

    public int getIdTipoComida() { return idTipoComida; }
    public void setIdTipoComida(int idTipoComida) { this.idTipoComida = idTipoComida; }

    public int getCantidadGramos() { return cantidadGramos; }
    public void setCantidadGramos(int cantidadGramos) { this.cantidadGramos = cantidadGramos; }

    public Date getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public Alimento getAlimento() { return alimento; }
    public void setAlimento(Alimento alimento) { this.alimento = alimento; }

    public String getNombreAlimento() {
        return alimento != null ? alimento.getNombre() : "";
    }

    public int getCaloriasCalculadas() {
        return alimento != null ? (alimento.getCalorias() * cantidadGramos) / 100 : 0;
    }

    public int getProteinasCalculadas() {
        return alimento != null ? (alimento.getProteina() * cantidadGramos) / 100 : 0;
    }

    public int getGrasasCalculadas() {
        return alimento != null ? (alimento.getGrasas() * cantidadGramos) / 100 : 0;
    }

    public int getCarbohidratosCalculados() {
        return alimento != null ? (alimento.getCarbohidratos() * cantidadGramos) / 100 : 0;
    }
}