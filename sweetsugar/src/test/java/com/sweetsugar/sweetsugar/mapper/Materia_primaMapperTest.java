
package com.sweetsugar.sweetsugar.mapper;

import com.sweetsugar.sweetsugar.dto.Materia_primaDTO;
import com.sweetsugar.sweetsugar.model.Materia_prima;
import com.sweetsugar.sweetsugar.model.Provedor;
import com.sweetsugar.sweetsugar.repository.ProvedorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class Materia_primaMapperTest {

    @Mock
    private ProvedorRepository provedorRepository;

    @InjectMocks
    private Materia_primaMapper mapper;

    @Test
    void convertirMateriaPrimaADTO() {

        Provedor provedor = new Provedor();
        provedor.setId_provedor(1L);

        Materia_prima materia = new Materia_prima();
        materia.setId_materia_prima(2L);
        materia.setNombre("Azúcar");
        materia.setEstado_aprobacion("Aprobada");
        materia.setFecha_recepcion(LocalDate.of(2026, 12, 1));
        materia.setProvedor(provedor);

        Materia_primaDTO dto = mapper.toDTO(materia);

        assertEquals(2L, dto.getId_materia_prima());
        assertEquals("Azúcar", dto.getNombre());
        assertEquals("Aprobada", dto.getEstado_aprobacion());
        assertEquals(LocalDate.of(2026, 12, 1), dto.getFecha_recepcion());
        assertEquals(1L, dto.getId_provedor());
    }

    @Test
    void convertirMateriaPrimaADTOsinProveedor() {

        Materia_prima materia = new Materia_prima();
        materia.setId_materia_prima(3L);
        materia.setNombre("Gelatina");
        materia.setEstado_aprobacion("Pendiente");

        Materia_primaDTO dto = mapper.toDTO(materia);

        assertEquals(3L, dto.getId_materia_prima());
        assertEquals("Gelatina", dto.getNombre());
        assertNull(dto.getId_provedor());
    }

    @Test
    void convertirDTOAMateriaPrima() {

        Provedor provedor = new Provedor();
        provedor.setId_provedor(1L);

        Materia_primaDTO dto = new Materia_primaDTO();
        dto.setId_materia_prima(4L);
        dto.setNombre("Colorante");
        dto.setEstado_aprobacion("Aprobada");
        dto.setFecha_recepcion(LocalDate.of(2026, 12, 2));
        dto.setId_provedor(1L);

        when(provedorRepository.findById(1L))
                .thenReturn(Optional.of(provedor));

        Materia_prima materia = mapper.toEntity(dto);

        assertEquals(4L, materia.getId_materia_prima());
        assertEquals("Colorante", materia.getNombre());
        assertEquals("Aprobada", materia.getEstado_aprobacion());
        assertEquals(LocalDate.of(2026, 12, 2), materia.getFecha_recepcion());
        assertEquals(1L, materia.getProvedor().getId_provedor());

        verify(provedorRepository).findById(1L);
    }

    @Test
    void convertirDTOAMateriaPrimaSinProveedor() {

        Materia_primaDTO dto = new Materia_primaDTO();
        dto.setId_materia_prima(5L);
        dto.setNombre("Saborizante");
        dto.setEstado_aprobacion("Pendiente");
        dto.setId_provedor(null);

        Materia_prima materia = mapper.toEntity(dto);

        assertEquals(5L, materia.getId_materia_prima());
        assertEquals("Saborizante", materia.getNombre());
        assertNull(materia.getProvedor());

        verifyNoInteractions(provedorRepository);
    }

    @Test
    void convertirDTOAProveedorInexistente() {

        Materia_primaDTO dto = new Materia_primaDTO();
        dto.setId_provedor(99L);

        when(provedorRepository.findById(99L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> mapper.toEntity(dto)
        );

        assertEquals("Proveedor no encontrado", exception.getMessage());
    }
}

