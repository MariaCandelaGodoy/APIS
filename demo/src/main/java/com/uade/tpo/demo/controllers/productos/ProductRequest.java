package com.uade.tpo.demo.controllers.productos;

import lombok.Data;

@Data
public class ProductRequest {
    private int id;
    private String descripcion;
    private double descuento;
    private String imagenUrl;
    private String nombre;
    private double precio;
    private int stock;
    private Long categoryId;
    private int seller_id;
}
