package com.sweetsugar.sweetsugar.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;


import java.util.List;

@Entity
@Table(name = "provedor")
@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
//@Builder

public class Provedor
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_provedor;

    @NotBlank(message = "el nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "el contacto es obligatorio")
    private String contacto;

    @NotBlank(message = "las certificaciones son obligatorias")
    private String certificaciones;

    @OneToMany(mappedBy = "provedor")//el mappedBy busca el atributo
    @JsonManagedReference("provedor-materia")//anotacion que evita que spring entre en un ciclo infinito al convertir el objeto json
    private List<Materia_prima> materiaPrima;//indica que ese provedor tendra una lista de materias p



}
