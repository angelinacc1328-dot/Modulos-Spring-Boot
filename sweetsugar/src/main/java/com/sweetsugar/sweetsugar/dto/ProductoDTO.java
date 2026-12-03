package com.sweetsugar.sweetsugar.dto;
import com.sweetsugar.sweetsugar.model.Producto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor

public class ProductoDTO {
    private Long id_producto;
    private String nombre;
    private String categoria;
    private LocalDate fecha_produccion;
    private LocalDate fecha_vencimiento;

}

