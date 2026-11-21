package com.sweetsugar.sweetsugar.mapper;
import com.sweetsugar.sweetsugar.dto.ProvedorDTO;
import com.sweetsugar.sweetsugar.model.Provedor;
import org.springframework.stereotype.Component;

@Component

public class ProvedorMapper
{
    public ProvedorDTO toDTO (Provedor provedor)
    {
        ProvedorDTO dto = new ProvedorDTO();
        dto.setId_provedor(provedor.getId_provedor());
        dto.setNombre(provedor.getNombre());
        dto.setContacto(provedor.getContacto());
        dto.setCertificaciones(provedor.getCertificaciones());
        return dto;
    }

    public Provedor toEntity (ProvedorDTO dto)
    {
        Provedor provedor = new Provedor();
        provedor.setId_provedor(dto.getId_provedor());
        provedor.setNombre(dto.getNombre());
        provedor.setContacto(dto.getContacto());
        provedor.setCertificaciones(dto.getCertificaciones());

        return provedor;
    }
}

