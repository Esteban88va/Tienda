package com.sena.tienda.servicesImplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.tienda.dto.ProductoDto;
import com.sena.tienda.dto.ProductoDtoResponse;
import com.sena.tienda.mapper.ProductoMapper;
import com.sena.tienda.models.usuario.Producto;
import com.sena.tienda.repositoryes.ProductoRepository;
import com.sena.tienda.services.ProductoService;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;


    @Override 
    @Transactional 

    //Registrar Producto
    public ProductoDtoResponse guardar(ProductoDto productoDto) {
        
        // Validar que el producto no exista en la base de datos
        Producto productoExistente = productoRepository.findByNom(productoDto.getNomb()).orElse(null);
        if (productoExistente != null) {
            throw new IllegalArgumentException(
                "El producto ya existe en la base de datos");
        }

        // Convertir el DTO a entidad
        Producto producto = productoMapper.convierteaEntidad(productoDto);

        // Guardar el producto en la base de datos
        Producto productoGuardado = productoRepository.save(producto);

        return productoMapper.convierteaDto(productoGuardado);

    }

    //Listar Productos
    @Override
    @Transactional(readOnly = true)
    public List<ProductoDtoResponse> listarTodos() {
        
        return productoRepository.findAll()
                .stream()
                .map(productoMapper::convierteaDto)
                .toList();
    }

    //Consultar Producto por Id
    @Override 
    @Transactional (readOnly = true)
    public ProductoDtoResponse consultarPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado" + id));
        return productoMapper.convierteaDto(producto);
    }

}
