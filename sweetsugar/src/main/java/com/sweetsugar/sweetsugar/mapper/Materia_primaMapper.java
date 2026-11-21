package com.sweetsugar.sweetsugar.mapper;
import com.sweetsugar.sweetsugar.dto.Materia_primaDTO;
import com.sweetsugar.sweetsugar.model.Materia_prima;
import org.springframework.stereotype.Component;

@Component


public class Materia_primaMapper
{
    public Materia_primaDTO toDTO (Materia_prima materia_prima)
    {
        Materia_primaDTO dto = new Materia_primaDTO();
        dto.setId_materia_prima(materia_prima.getId_materia_prima());
        dto.setNombre(materia_prima.getNombre());
        dto.setEstado_aprobacion(materia_prima.getEstado_aprobacion());
        dto.setFecha_recepcion(materia_prima.getFecha_recepcion());

        return dto;
    }

    public Materia_prima toEntity(Materia_primaDTO dto)
    {
        Materia_prima materia_prima = new Materia_prima();
        materia_prima.setId_materia_prima(dto.getId_materia_prima());
        materia_prima.setNombre(dto.getNombre());
        materia_prima.setEstado_aprobacion(dto.getEstado_aprobacion());
        materia_prima.setFecha_recepcion(dto.getFecha_recepcion());

        return materia_prima;
    }

}
