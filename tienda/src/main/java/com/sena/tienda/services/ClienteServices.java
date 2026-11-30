package com.sena.tienda.services;

import java.util.List;

import com.sena.tienda.dto.ClienteDto;
import com.sena.tienda.dto.ClienteDtoResponse;



public interface ClienteServices {

    ClienteDtoResponse guardar(ClienteDto clienteDto);

    List<ClienteDtoResponse> listarTodos();

    ClienteDtoResponse buscaCliId(Long id);

    ClienteDtoResponse actualizar(Long id, ClienteDto clienteDto);

    ClienteDtoResponse buscarPorDocumento(Byte tipoDocId, String numDoc);

    void eliminar(Long id);

}
