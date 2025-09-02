package com.uade.tpo.demo.service;

import com.uade.tpo.demo.entity.Product;
import com.uade.tpo.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productoRepository;

    public ProductService(ProductRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Product> getProductos() {
        return productoRepository.findAll()
                .stream()
                .filter(p -> p.getStock() > 0)
                .toList();
    }

    public List<Product> getProductosDisponibles() {
        return productoRepository.findAll()
                .stream()
                .filter(p -> p.getStock() > 0)
                .toList();
    }

    public Product crearProducto(Product producto) {
        return productoRepository.save(producto);
    }

    public Product actualizarProducto(Long id, Product editado) {
        return productoRepository.findById(id).map(p -> {
            p.setNombre(editado.getNombre());
            p.setDescripcion(editado.getDescripcion());
            p.setPrecio(editado.getPrecio());
            p.setStock(editado.getStock());
            p.setImagenUrl(editado.getImagenUrl());
            p.setDescuento(editado.getDescuento());
            return productoRepository.save(p);
        }).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public Optional<Product> getProductoById(Long id) {
        return productoRepository.findById(id);
    }

    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }
}
