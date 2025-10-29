package com.productos.productos_server.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.productos.productos_server.model.Categoria;
import com.productos.productos_server.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    List<Producto> findByCategoria(Categoria categoria);

}
