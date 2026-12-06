
package com.sweetsugar.sweetsugar.service;

import com.sweetsugar.sweetsugar.dto.Lotes_produccionDTO;
import com.sweetsugar.sweetsugar.mapper.Lotes_produccionMapper;
import com.sweetsugar.sweetsugar.model.Lotes_produccion;
import com.sweetsugar.sweetsugar.repository.Lotes_produccionRepository;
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
class Lotes_produccionServiceTest {

    @Mock
    private Lotes_produccionRepository lotes_ProduccionRepository;

    @Mock
    private Lotes_produccionMapper lotes_ProduccionMapper;

    @InjectMocks
    private Lotes_produccionService lotes_produccionService;

    @Test
    void obtenerTodos() {
        Lotes_produccion lote = new Lotes_produccion();
        Lotes_produccionDTO dto = new Lotes_produccionDTO();

        when(lotes_ProduccionRepository.findAll()).thenReturn(List.of(lote));
        when(lotes_ProduccionMapper.toDTO(lote)).thenReturn(dto);

        List<Lotes_produccionDTO> resultado =
                lotes_produccionService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals(dto, resultado.get(0));
        verify(lotes_ProduccionRepository).findAll();
    }

    @Test
    void obtenerPorId() {
        Lotes_produccion lote = new Lotes_produccion();
        Lotes_produccionDTO dto = new Lotes_produccionDTO();

        when(lotes_ProduccionRepository.findById(1L))
                .thenReturn(Optional.of(lote));
        when(lotes_ProduccionMapper.toDTO(lote)).thenReturn(dto);

        Lotes_produccionDTO resultado =
                lotes_produccionService.obtenerPorId(1L);

        assertEquals(dto, resultado);
    }

    @Test
    void obtenerPorIdNoExistente() {
        when(lotes_ProduccionRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> lotes_produccionService.obtenerPorId(99L));
    }

    @Test
    void guardar() {
        Lotes_produccionDTO dto = new Lotes_produccionDTO();
        Lotes_produccion lote = new Lotes_produccion();
        Lotes_produccion loteGuardado = new Lotes_produccion();

        when(lotes_ProduccionMapper.toEntity(dto)).thenReturn(lote);
        when(lotes_ProduccionRepository.save(lote)).thenReturn(loteGuardado);
        when(lotes_ProduccionMapper.toDTO(loteGuardado)).thenReturn(dto);

        Lotes_produccionDTO resultado =
                lotes_produccionService.guardar(dto);

        assertEquals(dto, resultado);
        verify(lotes_ProduccionRepository).save(lote);
    }

    @Test
    void actualizar() {
        Lotes_produccion lote = new Lotes_produccion();
        Lotes_produccion loteActualizado = new Lotes_produccion();
        Lotes_produccionDTO dto = new Lotes_produccionDTO();

        dto.setEstado("En proceso");

        when(lotes_ProduccionRepository.findById(1L))
                .thenReturn(Optional.of(lote));
        when(lotes_ProduccionMapper.toEntity(dto))
                .thenReturn(loteActualizado);
        when(lotes_ProduccionRepository.save(lote))
                .thenReturn(lote);
        when(lotes_ProduccionMapper.toDTO(lote))
                .thenReturn(dto);

        Lotes_produccionDTO resultado =
                lotes_produccionService.actualizar(1L, dto);

        assertEquals("En proceso", lote.getEstado());
        assertEquals(dto, resultado);
        verify(lotes_ProduccionMapper).toEntity(dto);
        verify(lotes_ProduccionRepository).save(lote);
    }

    @Test
    void actualizarNoExistente() {
        Lotes_produccionDTO dto = new Lotes_produccionDTO();

        when(lotes_ProduccionRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> lotes_produccionService.actualizar(99L, dto));

        verify(lotes_ProduccionMapper, never()).toEntity(dto);
    }

    @Test
    void eliminar() {
        when(lotes_ProduccionRepository.existsById(1L))
                .thenReturn(true);

        lotes_produccionService.eliminar(1L);

        verify(lotes_ProduccionRepository).deleteById(1L);
    }

    @Test
    void eliminarNoExistente() {
        when(lotes_ProduccionRepository.existsById(99L))
                .thenReturn(false);

        assertThrows(RuntimeException.class,
                () -> lotes_produccionService.eliminar(99L));

        verify(lotes_ProduccionRepository, never()).deleteById(99L);
    }
}
