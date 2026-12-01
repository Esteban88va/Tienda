package com.sena.tienda.services;

import java.util.List;

import com.sena.tienda.dto.AdministradorDto;
import com.sena.tienda.dto.AdministradorDtoResponse;

public interface AdministradorService {

    AdministradorDtoResponse guardar(AdministradorDto administradorDto);

    List<AdministradorDtoResponse> listarTodos();

    AdministradorDtoResponse buscaAdminId(Long id);

    AdministradorDtoResponse actualizar(Long id, AdministradorDto administradorDto);

    AdministradorDtoResponse buscarPorDocumento(Byte tipoDocId, String numDoc);

    void eliminar(Long id);
    
}
