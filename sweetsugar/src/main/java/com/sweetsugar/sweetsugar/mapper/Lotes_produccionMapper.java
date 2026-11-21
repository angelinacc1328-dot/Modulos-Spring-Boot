package com.sweetsugar.sweetsugar.mapper;
import com.sweetsugar.sweetsugar.dto.Lotes_produccionDTO;
import com.sweetsugar.sweetsugar.model.Lotes_produccion;
import org.springframework.stereotype.Component;

@Component


public class Lotes_produccionMapper
{
    public Lotes_produccionDTO toDTO(Lotes_produccion lotes_Produccion)
    {
        Lotes_produccionDTO dto = new Lotes_produccionDTO();
        dto.setId_lote_produccion(lotes_Produccion.getId_lote_produccion());
        dto.setFecha_inicio(lotes_Produccion.getFecha_inicio());
        dto.setFecha_fin(lotes_Produccion.getFecha_fin());
        dto.setEstado(lotes_Produccion.getEstado());
        return dto;
    }



    public Lotes_produccion toEntity(Lotes_produccionDTO dto)
    {
        Lotes_produccion lotes_Produccion = new Lotes_produccion();
        lotes_Produccion.setId_lote_produccion(dto.getId_lote_produccion());
        lotes_Produccion.setFecha_inicio(dto.getFecha_inicio());
        lotes_Produccion.setFecha_fin(dto.getFecha_fin());
        lotes_Produccion.setEstado(dto.getEstado());

        return lotes_Produccion;
    }
}
