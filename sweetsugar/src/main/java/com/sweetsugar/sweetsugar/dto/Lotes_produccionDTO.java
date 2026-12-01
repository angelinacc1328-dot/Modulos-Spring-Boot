package com.sweetsugar.sweetsugar.dto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Lotes_produccionDTO {
    private Long id_lote_produccion;
    private String fecha_inicio;
    private String fecha_fin;
    private String estado;

    private Long id_empleado;
    private Long id_producto;
    private Long id_materia_prima;

}
