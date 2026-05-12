package com.ulp.afinal.models;

public class Usuario {

    private int idUsuario;
    private String nombreUsuario;
    private String nombre;
    private String apellido;
    private int bandera;
    private String contrasena;
    private int idGenero;
    private int edad;
    private int altura;
    private int idNivelActividad;
    private int idObjetivo;
    private int idPeso;

    private int caloriasDiarias;



    public Usuario() {
    }

    public Usuario(int idUsuario, int idPeso, int idObjetivo, int idNivelActividad, int altura, int idGenero, int edad, String contrasena, String nombreUsuario, String nombre, String apellido, int bandera, int caloriasDiarias) {
        this.idUsuario = idUsuario;
        this.idPeso = idPeso;
        this.idObjetivo = idObjetivo;
        this.idNivelActividad = idNivelActividad;
        this.altura = altura;
        this.idGenero = idGenero;
        this.edad = edad;
        this.contrasena = contrasena;
        this.nombreUsuario = nombreUsuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.bandera = bandera;
        this.caloriasDiarias = caloriasDiarias;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getBandera() {
        return bandera;
    }

    public void setBandera(int bandera) {
        this.bandera = bandera;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public int getIdGenero() {
        return idGenero;
    }

    public void setIdGenero(int idGenero) {
        this.idGenero = idGenero;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public int getIdNivelActividad() {
        return idNivelActividad;
    }

    public void setIdNivelActividad(int idNivelActividad) {
        this.idNivelActividad = idNivelActividad;
    }

    public int getIdObjetivo() {
        return idObjetivo;
    }

    public void setIdObjetivo(int idObjetivo) {
        this.idObjetivo = idObjetivo;
    }

    public int getIdPeso() {
        return idPeso;
    }

    public void setIdPeso(int idPeso) {
        this.idPeso = idPeso;
    }

    public int getCaloriasDiarias() {
        return caloriasDiarias;
    }

    public void setCaloriasDiarias(int caloriasDiarias) {
        this.caloriasDiarias = caloriasDiarias;
    }
}


