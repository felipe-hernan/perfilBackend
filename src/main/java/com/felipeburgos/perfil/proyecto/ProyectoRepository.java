package com.felipeburgos.perfil.proyecto;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {

    List<Proyecto> findAllByOrderByOrdenAsc();
}