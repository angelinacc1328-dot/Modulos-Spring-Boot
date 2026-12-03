package com.sweetsugar.sweetsugar.dto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Lotes_produccionDTO {
    private Long id_lote_produccion;
    private LocalDate fecha_inicio;
    private LocalDate fecha_fin;
    private String estado;

    private Long id_empleado;
    private Long id_producto;
    private Long id_materia_prima;

}
