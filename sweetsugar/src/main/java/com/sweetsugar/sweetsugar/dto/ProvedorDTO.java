package com.sweetsugar.sweetsugar.dto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ProvedorDTO {
    private Long id_provedor;
    private String nombre;
    private String contacto;
    private String certificaciones;

}

