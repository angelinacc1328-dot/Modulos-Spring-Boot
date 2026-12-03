package com.sweetsugar.sweetsugar.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

import java.time.LocalDate;
import java.util.List;


@Entity
@Table(name = "materia_prima")
@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
//@Builder


public class Materia_prima
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_materia_prima;

    @NotBlank(message = "el nombre es obligatorio")
    private String nombre;

    @NotNull(message = "la fecha de recepcion es obligatoria")
    private LocalDate fecha_recepcion;

    @NotBlank(message = "el estado de aprobacion es obligatorio")
    private String estado_aprobacion;

    @ManyToOne//muchas materia primas pertenecen a un solo provedor
    @JoinColumn(name = "id_provedor")//este le dice a hibernate que la llave foranea es id_provedor
    @JsonBackReference("provedor-materia")//anotacion que evita que spring entre en un ciclo infinito al convertir el objeto json
    private Provedor provedor;

    @OneToMany(mappedBy = "materia_prima")
    @JsonManagedReference("materia-lote")
    private List<Lotes_produccion> lotesProduccion;
}
