package com.felipeburgos.perfil.experiencia;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ExperienciaRepository extends JpaRepository<Experiencia, Long> {

    List<Experiencia> findAllByOrderByOrdenAsc();
}