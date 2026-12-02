package com.sena.tienda.repositoryes;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tienda.models.usuario.Producto;


public interface ProductoRepository extends JpaRepository<Producto, Long> {

    //Metodo para buscar un producto por su nombre
    Optional<Producto>  findByNom(String nom);

    boolean existsByNom(String nom);

}
