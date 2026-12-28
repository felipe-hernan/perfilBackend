package com.felipeburgos.perfil.educacion;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "educacion")
@Getter
@Setter
@NoArgsConstructor
public class Educacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(nullable = false, length = 150)
    private String institucion;

    @Column(name = "anio_inicio", nullable = false)
    private Integer anioInicio;

    @Column(name = "anio_fin")
    private Integer anioFin;

    @Column(length = 1000)
    private String descripcion;

    @Column(nullable = false)
    private Integer orden;
}