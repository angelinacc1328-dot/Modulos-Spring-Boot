package com.sweetsugar.sweetsugar.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "lotes_produccion")
@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
//@Builder

public class Lotes_produccion
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_lote_produccion;

    @NotNull(message = "la fecha de inicio es obligatoria")
    private LocalDate fecha_inicio;

    @NotNull(message = "la fecha fin  es obligatoria")
    private LocalDate fecha_fin;

    @NotBlank(message = "el estado es obligatorio")
    private String estado;


    @ManyToOne
    @JoinColumn(name = "id_empleado")
    @JsonBackReference("empleado-lote")
    private Empleado empleado;



    @NotNull(message = "el producto es obligatorio")
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_producto", nullable = false)
    @JsonBackReference("producto-lote")
    private Producto producto;



    @ManyToOne
    @JoinColumn(name = "id_materia_prima")
    @JsonBackReference("materia-lote")
    private Materia_prima materia_prima;
}
