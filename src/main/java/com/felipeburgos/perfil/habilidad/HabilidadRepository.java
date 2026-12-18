package com.felipeburgos.perfil.habilidad;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface HabilidadRepository extends JpaRepository<Habilidad, Long> {

    List<Habilidad> findAllByOrderByOrdenAsc();
}