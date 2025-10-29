package com.productos.productos_server.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.productos.productos_server.model.Categoria;

public interface CategoriaRepository  extends JpaRepository<Categoria, Integer>{

}
