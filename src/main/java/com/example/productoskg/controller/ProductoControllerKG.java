package com.example.productoskg.controller;

import com.example.productoskg.entity.ProductoKG;
import com.example.productoskg.service.ProductoServiceKG;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoControllerKG {

    private final ProductoServiceKG service;

    public ProductoControllerKG(ProductoServiceKG service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductoKG> listarTodos() {
        return service.obtenerTodos();
    }

    @GetMapping("/activos")
    public List<ProductoKG> listarActivos() {
        return service.obtenerActivos();
    }
}
