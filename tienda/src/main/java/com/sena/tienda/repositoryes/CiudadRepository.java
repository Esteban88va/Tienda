package com.sena.tienda.repositoryes;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tienda.models.usuario.Ciudad;


public interface CiudadRepository extends JpaRepository<Ciudad, String> {
    // Método para obtener todas las ciudades de un departamento específico
    List<Ciudad> findByDepartamentoCodigo(String codigo);

}
