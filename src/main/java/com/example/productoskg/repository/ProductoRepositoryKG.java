package com.example.productoskg.repository;

import com.example.productoskg.entity.ProductoKG;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepositoryKG extends JpaRepository<ProductoKG, Long> {

    List<ProductoKG> findByActivoTrue();
}
