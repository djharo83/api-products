package com.djharo.api.product.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "productos")
@Getter
@Setter// Lombok genera automáticamente: Getters y Setters
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String marca;

    @Column(nullable = false, length = 50)
    private String categoria;

    // Usamos BigDecimal para dinero (mapea directo al DECIMAL(10,2) de MySQL)
    @Column(nullable = false)
    private BigDecimal precio;

    private Integer stock;


    // 1. Fecha de creación (Solo se inserta una vez, nunca se edita)
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    // 2. Nueva columna: Fecha de última actualización (Permite modificaciones)
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    // Este método se ejecuta AUTOMÁTICAMENTE solo en el primer INSERT
    @PrePersist
    protected void onCreate() {
        this.fechaCreacion = LocalDateTime.now();
        this.fechaActualizacion = LocalDateTime.now(); // Al nacer, ambas fechas coinciden
    }

    // Este método se ejecuta AUTOMÁTICAMENTE cada vez que haces un UPDATE (.save() de un id existente)
    @PreUpdate
    protected void onUpdate() {
        this.fechaActualizacion = LocalDateTime.now();
    }
}
