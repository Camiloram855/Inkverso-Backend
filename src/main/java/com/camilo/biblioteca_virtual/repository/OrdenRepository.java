package com.camilo.biblioteca_virtual.repository;

import com.camilo.biblioteca_virtual.model.Orden;
import com.camilo.biblioteca_virtual.model.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface OrdenRepository extends JpaRepository<Orden, Long> {
    // Todas las órdenes de un usuario
    List<Orden> findByUsuario(Usuario usuario);

    // Con paginación
    Page<Orden> findByUsuario(Usuario usuario, Pageable pageable);

    // Traer una orden con sus detalles ya cargados (fetch join) para evitar N+1
    @Query("SELECT o FROM Orden o LEFT JOIN FETCH o.detalles WHERE o.id = :id")
    Optional<Orden> findByIdConDetalles(@Param("id") Long id);
}
