package com.productos.productos_server.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.productos.productos_server.model.Categoria;
import com.productos.productos_server.model.Producto;
import com.productos.productos_server.repository.CategoriaRepository;
import com.productos.productos_server.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Producto guardar(Producto p) {
        return productoRepository.save(p);
    }

    public List<Producto> listarPorCategoria(Integer categoriaId) {
        Categoria categoria = categoriaRepository.findById(categoriaId).orElseThrow();
        return productoRepository.findByCategoria(categoria);
    }

    public void eliminar(Integer id) {
        productoRepository.deleteById(id);
    }

}
