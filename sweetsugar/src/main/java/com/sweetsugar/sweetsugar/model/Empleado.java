package com.sweetsugar.sweetsugar.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.List;

@Entity
@Table (name="empleado")
@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
//@Builder


public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_empleado;

    @NotBlank(message = "el nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "el cargo es obligatorio")
    private String cargo;

    @NotBlank(message = "el area es obligatoria")
    private String area;

    @OneToMany(mappedBy = "empleado")
    @JsonManagedReference("empleado-lote")
    private List<Lotes_produccion> lotesProduccion;
}
