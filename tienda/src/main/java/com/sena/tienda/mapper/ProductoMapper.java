package com.sena.tienda.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.tienda.dto.ProductoDto;
import com.sena.tienda.dto.ProductoDtoResponse;
import com.sena.tienda.models.usuario.Producto;

@Mapper (componentModel = "spring")
public interface ProductoMapper {

    //Entidad a DTO
    @Mapping(source ="nom", target = "nomb")
    @Mapping(source ="des", target = "descri")
    @Mapping(source ="precio", target = "precio")
    @Mapping(source ="stock", target = "stock")
    ProductoDtoResponse convierteaDto(Producto producto);

    //Dto a Entidad
    @Mapping (source ="nomb", target = "nom")
    @Mapping (source ="descri", target = "des")
    @Mapping (source ="precio", target = "precio")
    @Mapping (source ="stock", target = "stock")
    Producto convierteaEntidad(ProductoDto productoDto);

}