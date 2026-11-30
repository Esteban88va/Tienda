package com.sena.tienda.mapper;

import com.sena.tienda.dto.ClienteDto;
import com.sena.tienda.dto.ClienteDtoResponse;
import com.sena.tienda.models.usuario.Cliente;


public interface ClienteMapper {

    //de Cliente a ClienteDto
    ClienteDtoResponse toDto(Cliente cliente);

    //de ClienteDto a Cliente
    Cliente toEntidad(ClienteDto clienteDto);

}
