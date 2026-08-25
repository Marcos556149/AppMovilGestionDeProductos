package com.example.repository;

import com.example.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio encargado de la persistencia en la base de datos de la entidad {@link Producto}
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto,String> {

}
