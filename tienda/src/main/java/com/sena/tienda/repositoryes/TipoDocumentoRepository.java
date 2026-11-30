package com.sena.tienda.repositoryes;


import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tienda.models.usuario.TipoDocumento;



public interface TipoDocumentoRepository extends JpaRepository<TipoDocumento, Byte> {

}
