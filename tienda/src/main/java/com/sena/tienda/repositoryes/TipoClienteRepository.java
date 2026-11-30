package com.sena.tienda.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tienda.models.usuario.TiposCliente;


public interface TipoClienteRepository extends JpaRepository<TiposCliente, Byte> {

}
