package com.example.practica;

public class Inscritos {

    private String codigo;
    private String nombre;
    private int edad;

    public String getCodigo() {
        return codigo;
    }

    public int getEdad() {
        return edad;
    }

    public String getNombre() {
        return nombre;
    }

    public Inscritos(String codigo, String nombre, int edad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.edad = edad;
    }
}
