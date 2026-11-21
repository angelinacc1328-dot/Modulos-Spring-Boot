package com.sweetsugar.sweetsugar.model;

import com.sweetsugar.sweetsugar.dto.ClientesDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.stereotype.Component;

@Entity // una tabla es una entidad le dice a spring boot y jpa : esta clase de java representa una tabla en la base de datos
@Table (name ="clientes")
@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
//@Builder

public class Clientes
{
 @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//dice que el id es autoincremental, la bd lo genera automaticamente
    private Long id_cliente;

 @NotBlank(message = "el nombre es obligatorio")
    private String nombre;

 @NotBlank(message = "el telefono es obligatorio")
    private String telefono;

 @NotBlank(message = "la direccion es obligatoria")
    private String direccion;
}
