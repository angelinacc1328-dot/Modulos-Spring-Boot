package com.sweetsugar.sweetsugar.dto;
import com.sweetsugar.sweetsugar.model.Producto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;


@Data
@NoArgsConstructor
@AllArgsConstructor

public class ProductoDTO {
    private Long id_producto;
    private String nombre;
    private String categoria;
    private String fecha_produccion;
    private String fecha_vencimiento;

}

