package com.example.userservice.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Double precio;
    private Integer stock;
    private String emailProveedor; // ← NUEVO

    public Product() {
    }

    public Product(Long id, String nombre, Double precio, Integer stock, String emailProveedor) { // ← ACTUALIZADO
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.emailProveedor = emailProveedor; // ← NUEVO
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    // ← NUEVO
    public String getEmailProveedor() {
        return emailProveedor;
    }
}