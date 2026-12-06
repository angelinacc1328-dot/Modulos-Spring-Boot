
package com.sweetsugar.sweetsugar.mapper;

import com.sweetsugar.sweetsugar.dto.ProvedorDTO;
import com.sweetsugar.sweetsugar.model.Provedor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProvedorMapperTest {

    private final ProvedorMapper mapper = new ProvedorMapper();

    @Test
    void convertirProvedorADTO() {

        Provedor provedor = new Provedor();
        provedor.setId_provedor(1L);
        provedor.setNombre("Dulces del Valle");
        provedor.setContacto("3001234567");
        provedor.setCertificaciones("ISO 9001");

        ProvedorDTO dto = mapper.toDTO(provedor);

        assertEquals(1L, dto.getId_provedor());
        assertEquals("Dulces del Valle", dto.getNombre());
        assertEquals("3001234567", dto.getContacto());
        assertEquals("ISO 9001", dto.getCertificaciones());
    }

    @Test
    void convertirDTOAProvedor() {

        ProvedorDTO dto = new ProvedorDTO();
        dto.setId_provedor(2L);
        dto.setNombre("Materia Prima SAS");
        dto.setContacto("3109876543");
        dto.setCertificaciones("BPM");

        Provedor provedor = mapper.toEntity(dto);

        assertEquals(2L, provedor.getId_provedor());
        assertEquals("Materia Prima SAS", provedor.getNombre());
        assertEquals("3109876543", provedor.getContacto());
        assertEquals("BPM", provedor.getCertificaciones());
    }
}
