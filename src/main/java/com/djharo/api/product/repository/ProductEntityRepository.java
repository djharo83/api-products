package com.djharo.api.product.repository;

import com.djharo.api.product.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductEntityRepository extends JpaRepository<ProductEntity, Integer> {
    // Al heredar de JpaRepository, automáticamente ganas:
    // .save(producto)     -> Para Crear y Actualizar
    // .findById(id)       -> Para Buscar por ID
    // .findAll()          -> Para Listar todos
    // .deleteById(id)     -> Para Eliminar
}
