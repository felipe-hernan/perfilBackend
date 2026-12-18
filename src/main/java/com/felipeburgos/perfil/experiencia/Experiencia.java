package com.felipeburgos.perfil.experiencia;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "experiencia")
@Getter
@Setter
@NoArgsConstructor
public class Experiencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String cargo;

    @Column(name = "anio_inicio", nullable = false)
    private Integer anioInicio;

    @Column(name = "anio_fin")
    private Integer anioFin;

    @Column(length = 1000)
    private String descripcion;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(nullable = false)
    private Integer orden;
}