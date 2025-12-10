package com.lta.cursoapis.curso_introduccion_apis.repository;

import com.lta.cursoapis.curso_introduccion_apis.model.entity.EstadoProducto;
import com.lta.cursoapis.curso_introduccion_apis.model.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findByNombreProducto(String nombreProducto);

    Optional<Producto> findByIdProducto(Long idProducto);

    List<Producto> findByEstadoProducto(EstadoProducto estadoProducto);

}
