package com.sena.tienda.services;

import java.util.List;

import com.sena.tienda.dto.ProductoDto;
import com.sena.tienda.dto.ProductoDtoResponse;

public interface ProductoService {

    //Registrar un producto
    ProductoDtoResponse guardar(ProductoDto productoDto);

    //Listar
    List<ProductoDtoResponse> listarTodos();

    //Consultar producto por Id
    ProductoDtoResponse consultarPorId(Long id);

    // Actualizar producto
    ProductoDtoResponse actualizar(Long id, ProductoDto productoDto);

    // Eliminar producto
    void eliminar(Long id);    
}
