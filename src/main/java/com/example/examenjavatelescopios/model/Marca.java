package com.example.examenjavatelescopios.model;

import java.util.Objects;

public class Marca {

    private int id;
    private String nombre;
    private String pais;

    public Marca(int id, String nombre, String pais) {
        this.id = id;
        setNombre(nombre);
        setPais(pais);
    }

    public Marca(String nombre, String pais){
        setNombre(nombre);
        setPais(pais);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la marca es obligatorio.");
        }
            this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        if (pais == null || pais.isBlank()) {
            throw new IllegalArgumentException("El país de la marca es obligatorio.");
        }
        this.pais = pais;
    }

    @Override
    public String toString() {
        return nombre;
    }
    @Override
    public boolean equals (Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Marca marca = (Marca) o;
        return id == marca.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
