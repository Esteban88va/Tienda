package com.sena.tienda.mapper;

import com.sena.tienda.dto.AdministradorDto;
import com.sena.tienda.dto.AdministradorDtoResponse;
import com.sena.tienda.models.usuario.Administrador;

public interface AdministradorMapper {

    // De Entidad a DTO
    AdministradorDtoResponse toDto(Administrador administrador);

    // De DTO a Entidad
    Administrador toEntidad(AdministradorDto administradorDto);
    
}
