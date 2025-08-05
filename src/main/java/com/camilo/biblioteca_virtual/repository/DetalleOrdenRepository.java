package com.camilo.biblioteca_virtual.repository;

import com.camilo.biblioteca_virtual.model.DetalleOrden;
import com.camilo.biblioteca_virtual.model.Orden;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetalleOrdenRepository extends JpaRepository<DetalleOrden, Long> {
    // Todos los detalles asociados a una orden
    List<DetalleOrden> findByOrden(Orden orden);
}
