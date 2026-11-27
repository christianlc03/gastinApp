package com.lopaya.categoria.infraestructure.persistence;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "CategoriaEntity")
@Table(name = "categorias")
@Getter
@Setter
public class CategoriaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer categoriaEntityId;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "color")
    private String color;

    public CategoriaEntity(Integer categoriaEntityId, String nombre, String color) {
        this.categoriaEntityId = categoriaEntityId;
        this.nombre = nombre;
        this.color = color;
    }

    public CategoriaEntity(Integer categoriaEntityId) {
        this.categoriaEntityId = categoriaEntityId;
    }

    public CategoriaEntity() {

    }
}
