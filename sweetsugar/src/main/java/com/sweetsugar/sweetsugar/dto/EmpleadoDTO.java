package com.sweetsugar.sweetsugar.dto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EmpleadoDTO {
    private Long id_empleado;
    private String nombre;
    private String cargo;
    private String area;
}
