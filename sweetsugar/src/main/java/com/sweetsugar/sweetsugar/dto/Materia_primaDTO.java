package com.sweetsugar.sweetsugar.dto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Materia_primaDTO {
    private Long id_materia_prima;
    private String nombre;
    private String fecha_recepcion;
    private String estado_aprobacion;
    private Long id_provedor;

}
