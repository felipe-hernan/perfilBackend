package com.felipeburgos.perfil.educacion;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EducacionRepository extends JpaRepository<Educacion, Long> {

    List<Educacion> findAllByOrderByOrdenAsc();
}