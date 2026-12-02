package com.sena.tienda.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.tienda.dto.ProductoDto;
import com.sena.tienda.dto.ProductoDtoResponse;
import com.sena.tienda.services.ProductoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping("api/productos")
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService productoService;

    // Registrar nuevo producto
    @PostMapping
    public ResponseEntity<ProductoDtoResponse> guardar(@Valid @RequestBody ProductoDto productoDto) {
        ProductoDtoResponse productoGuardado = productoService.guardar(productoDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(productoGuardado);
    }

    //Listar Productos
    @GetMapping
    public ResponseEntity<List<ProductoDtoResponse>> listarTodos() {
        return ResponseEntity.ok(productoService.listarTodos());
    }
    


}
