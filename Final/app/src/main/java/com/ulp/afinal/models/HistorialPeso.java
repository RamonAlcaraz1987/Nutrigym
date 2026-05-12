package com.ulp.afinal.models;

import java.util.Date;


    public class HistorialPeso {

        private int idHistorial;
        private int idUsuario;
        private int idPeso;
        private Date fechaRegistro;
        private int peso;

        public HistorialPeso() {
        }

        public int getIdHistorial() { return idHistorial; }
        public void setIdHistorial(int idHistorial) { this.idHistorial = idHistorial; }

        public int getIdUsuario() { return idUsuario; }
        public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

        public int getIdPeso() { return idPeso; }
        public void setIdPeso(int idPeso) { this.idPeso = idPeso; }

        public Date getFechaRegistro() { return fechaRegistro; }
        public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

        public int getPeso() { return peso; }
        public void setPeso(int peso) { this.peso = peso; }
    }

