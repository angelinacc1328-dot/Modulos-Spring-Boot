
package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.dto.Lotes_produccionDTO;
import com.sweetsugar.sweetsugar.service.Lotes_produccionService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class Lotes_produccionControllerTest {

    @Mock
    private Lotes_produccionService lotesProduccionService;

    @InjectMocks
    private Lotes_produccionController lotesProduccionController;

    @Test
    void obtenerTodosLosLotes() {
        Lotes_produccionDTO lote = new Lotes_produccionDTO();
        lote.setId_lote_produccion(1L);
        lote.setFecha_inicio(LocalDate.of(2026, 1, 10));
        lote.setFecha_fin(LocalDate.of(2026, 1, 12));
        lote.setEstado("Finalizado");
        lote.setId_empleado(1L);
        lote.setId_producto(2L);
        lote.setId_materia_prima(3L);

        when(lotesProduccionService.obtenerTodos()).thenReturn(List.of(lote));

        List<Lotes_produccionDTO> resultado = lotesProduccionController.getALl();

        assertEquals(1, resultado.size());
        assertEquals("Finalizado", resultado.get(0).getEstado());
        assertEquals(1L, resultado.get(0).getId_empleado());

        verify(lotesProduccionService).obtenerTodos();
    }

    @Test
    void obtenerLotePorId() {
        Lotes_produccionDTO lote = new Lotes_produccionDTO();
        lote.setId_lote_produccion(1L);
        lote.setEstado("En proceso");

        when(lotesProduccionService.obtenerPorId(1L)).thenReturn(lote);

        Lotes_produccionDTO resultado = lotesProduccionController.getById(1L);

        assertEquals(1L, resultado.getId_lote_produccion());
        assertEquals("En proceso", resultado.getEstado());

        verify(lotesProduccionService).obtenerPorId(1L);
    }

    @Test
    void crearLote() {
        Lotes_produccionDTO dto = new Lotes_produccionDTO();
        dto.setFecha_inicio(LocalDate.of(2026, 1, 10));
        dto.setFecha_fin(LocalDate.of(2026, 1, 12));
        dto.setEstado("En proceso");
        dto.setId_empleado(1L);
        dto.setId_producto(2L);
        dto.setId_materia_prima(3L);

        Lotes_produccionDTO guardado = new Lotes_produccionDTO();
        guardado.setId_lote_produccion(1L);
        guardado.setFecha_inicio(LocalDate.of(2026, 1, 10));
        guardado.setFecha_fin(LocalDate.of(2026, 1, 12));
        guardado.setEstado("En proceso");
        guardado.setId_empleado(1L);
        guardado.setId_producto(2L);
        guardado.setId_materia_prima(3L);

        when(lotesProduccionService.guardar(dto)).thenReturn(guardado);

        Lotes_produccionDTO resultado = lotesProduccionController.create(dto);

        assertEquals(1L, resultado.getId_lote_produccion());
        assertEquals("En proceso", resultado.getEstado());

        verify(lotesProduccionService).guardar(dto);
    }

    @Test
    void actualizarLote() {
        Lotes_produccionDTO dto = new Lotes_produccionDTO();
        dto.setFecha_inicio(LocalDate.of(2026, 2, 10));
        dto.setFecha_fin(LocalDate.of(2026, 2, 12));
        dto.setEstado("Finalizado");
        dto.setId_empleado(1L);
        dto.setId_producto(2L);
        dto.setId_materia_prima(3L);

        when(lotesProduccionService.actualizar(1L, dto)).thenReturn(dto);

        Lotes_produccionDTO resultado = lotesProduccionController.update(1L, dto);

        assertEquals("Finalizado", resultado.getEstado());
        assertEquals(LocalDate.of(2026, 2, 10), resultado.getFecha_inicio());

        verify(lotesProduccionService).actualizar(1L, dto);
    }

    @Test
    void eliminarLote() {
        doNothing().when(lotesProduccionService).eliminar(1L);

        assertDoesNotThrow(() -> lotesProduccionController.delete(1L));

        verify(lotesProduccionService).eliminar(1L);
    }
}

