package com.sweetsugar.sweetsugar.model;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDate;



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

   @NotNull(message = "la fecha de produccion es obligatoria")
    private LocalDate fecha_produccion;

   @NotNull(message = "la fecha de vencimiento es obligatoria")
    private LocalDate fecha_vencimiento;

   @OneToMany(mappedBy = "producto")
    @JsonManagedReference("producto-lote")
    private List<Lotes_produccion> lotesProduccion;
}
