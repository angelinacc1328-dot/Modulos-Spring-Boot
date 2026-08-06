package com.sweetsugar.sweetsugar.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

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

    @NotBlank(message = "la fecha de inicio es obligatoria")
    private String fecha_inicio;

    @NotBlank(message = "la fecha fin  es obligatoria")
    private String fecha_fin;

    @NotBlank(message = "el estado es obligatorio")
    private String estado;


    @ManyToOne
    @JoinColumn(name = "id_empleado")
    @JsonBackReference("empleado-lote")
    private Empleado empleado;



    @ManyToOne
    @JoinColumn(name = "id_producto")
    @JsonBackReference("producto-lote")
    private Producto producto;



    @ManyToOne
    @JoinColumn(name = "id_materia_prima")
    @JsonBackReference("materia-lote")
    private Materia_prima materia_prima;
}
