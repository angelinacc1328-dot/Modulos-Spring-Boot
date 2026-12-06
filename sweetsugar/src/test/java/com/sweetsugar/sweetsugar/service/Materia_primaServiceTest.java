
package com.sweetsugar.sweetsugar.service;

import com.sweetsugar.sweetsugar.dto.Materia_primaDTO;
import com.sweetsugar.sweetsugar.mapper.Materia_primaMapper;
import com.sweetsugar.sweetsugar.model.Materia_prima;
import com.sweetsugar.sweetsugar.repository.Materia_primaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class Materia_primaServiceTest {

    @Mock
    private Materia_primaRepository materia_primaRepository;

    @Mock
    private Materia_primaMapper materia_primaMapper;

    @InjectMocks
    private Materia_primaService materia_primaService;

    @Test
    void obtenerTodos() {
        Materia_prima materia = new Materia_prima();
        Materia_primaDTO dto = new Materia_primaDTO();

        when(materia_primaRepository.findAll()).thenReturn(List.of(materia));
        when(materia_primaMapper.toDTO(materia)).thenReturn(dto);

        List<Materia_primaDTO> resultado = materia_primaService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals(dto, resultado.get(0));
        verify(materia_primaRepository).findAll();
        verify(materia_primaMapper).toDTO(materia);
    }

    @Test
    void obtenerPorId() {
        Materia_prima materia = new Materia_prima();
        Materia_primaDTO dto = new Materia_primaDTO();

        when(materia_primaRepository.findById(1L)).thenReturn(Optional.of(materia));
        when(materia_primaMapper.toDTO(materia)).thenReturn(dto);

        Materia_primaDTO resultado = materia_primaService.obtenerPorId(1L);

        assertEquals(dto, resultado);
    }

    @Test
    void obtenerPorIdNoExistente() {
        when(materia_primaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> materia_primaService.obtenerPorId(99L));
    }

    @Test
    void guardar() {
        Materia_primaDTO dto = new Materia_primaDTO();
        Materia_prima materia = new Materia_prima();
        Materia_prima materiaGuardada = new Materia_prima();

        when(materia_primaMapper.toEntity(dto)).thenReturn(materia);
        when(materia_primaRepository.save(materia)).thenReturn(materiaGuardada);
        when(materia_primaMapper.toDTO(materiaGuardada)).thenReturn(dto);

        Materia_primaDTO resultado = materia_primaService.guardar(dto);

        assertEquals(dto, resultado);
        verify(materia_primaRepository).save(materia);
    }

    @Test
    void actualizar() {
        Materia_prima materia = new Materia_prima();
        Materia_prima materiaActualizada = new Materia_prima();
        Materia_primaDTO dto = new Materia_primaDTO();

        dto.setNombre("Azúcar");
        dto.setEstado_aprobacion("Aprobada");

        when(materia_primaRepository.findById(1L)).thenReturn(Optional.of(materia));
        when(materia_primaMapper.toEntity(dto)).thenReturn(materiaActualizada);
        when(materia_primaRepository.save(materia)).thenReturn(materia);
        when(materia_primaMapper.toDTO(materia)).thenReturn(dto);

        Materia_primaDTO resultado = materia_primaService.actualizar(1L, dto);

        assertEquals("Azúcar", materia.getNombre());
        assertEquals("Aprobada", materia.getEstado_aprobacion());
        assertEquals(dto, resultado);
    }

    @Test
    void actualizarNoExistente() {
        Materia_primaDTO dto = new Materia_primaDTO();

        when(materia_primaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> materia_primaService.actualizar(99L, dto));
    }

    @Test
    void eliminar() {
        when(materia_primaRepository.existsById(1L)).thenReturn(true);

        materia_primaService.eliminar(1L);

        verify(materia_primaRepository).deleteById(1L);
    }

    @Test
    void eliminarNoExistente() {
        when(materia_primaRepository.existsById(99L)).thenReturn(false);

        assertThrows(RuntimeException.class,
                () -> materia_primaService.eliminar(99L));

        verify(materia_primaRepository, never()).deleteById(99L);
    }
}
