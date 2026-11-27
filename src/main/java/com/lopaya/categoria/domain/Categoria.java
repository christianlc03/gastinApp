package com.lopaya.categoria.domain;

import java.util.Objects;

public class Categoria {

    private Integer categoriaId;
    private String nombre;
    private String color;

    public Categoria(Integer categoriaId, String nombre, String color) {
        this.categoriaId = categoriaId;
        this.nombre = nombre;
        this.color = color;
    }

    public Integer getCategoriaId() {
        return categoriaId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getColor() {
        return color;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Categoria categoria = (Categoria) o;
        return Objects.equals(categoriaId, categoria.categoriaId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(categoriaId);
    }
}
