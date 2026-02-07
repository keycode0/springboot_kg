package com.example.productoskg.service;

import com.example.productoskg.entity.ProductoKG;
import com.example.productoskg.repository.ProductoRepositoryKG;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServiceKG {

    private final ProductoRepositoryKG repository;

    public ProductoServiceKG(ProductoRepositoryKG repository) {
        this.repository = repository;
    }

    public List<ProductoKG> obtenerTodos() {
        return repository.findAll();
    }

    public List<ProductoKG> obtenerActivos() {
        return repository.findByActivoTrue();
    }
}
