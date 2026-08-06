package com.sweetsugar.sweetsugar.model;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Entity
@Table(name="producto")
@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
//@Builder

public class Producto
{
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_producto;

   @NotBlank(message = "el nombre es obligatorio")
    private String nombre;

   @NotBlank(message = "la categoria es obligatoria")
    private String categoria;

   @NotBlank(message = "la fecha de produccion es obligatoria")
    private String fecha_produccion;

   @NotBlank(message = "la fecha de vencimiento es obligatoria")
    private String fecha_vencimiento;

   @OneToMany(mappedBy = "producto")
    @JsonManagedReference("producto-lote")
    private List<Lotes_produccion> lotesProduccion;
}
