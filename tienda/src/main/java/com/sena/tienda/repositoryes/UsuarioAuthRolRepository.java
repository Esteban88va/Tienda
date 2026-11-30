package com.sena.tienda.repositoryes;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tienda.models.auth.UsuarioAuthRol;

public interface UsuarioAuthRolRepository  extends JpaRepository<UsuarioAuthRol, Long> {

}
