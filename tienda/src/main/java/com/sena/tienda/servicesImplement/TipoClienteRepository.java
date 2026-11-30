package com.sena.tienda.servicesImplement;
import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tienda.enums.TipoCliente;


public interface TipoClienteRepository extends JpaRepository<TipoCliente, Byte> {

}
