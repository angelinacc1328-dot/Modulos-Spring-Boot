
package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.dto.Materia_primaDTO;
import com.sweetsugar.sweetsugar.service.Materia_primaService;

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
class Materia_primaControllerTest {

    @Mock
    private Materia_primaService materiaPrimaService;

    @InjectMocks
    private Materia_primaController materiaPrimaController;

    @Test
    void obtenerTodasLasMateriasPrimas() {
        Materia_primaDTO materia = new Materia_primaDTO();
        materia.setId_materia_prima(1L);
        materia.setNombre("Azucar");
        materia.setFecha_recepcion(LocalDate.of(2026, 1, 10));
        materia.setEstado_aprobacion("Aprobada");
        materia.setId_provedor(2L);

        when(materiaPrimaService.obtenerTodos()).thenReturn(List.of(materia));

        List<Materia_primaDTO> resultado = materiaPrimaController.getALL();

        assertEquals(1, resultado.size());
        assertEquals("Azucar", resultado.get(0).getNombre());
        assertEquals("Aprobada", resultado.get(0).getEstado_aprobacion());

        verify(materiaPrimaService).obtenerTodos();
    }

    @Test
    void obtenerMateriaPrimaPorId() {
        Materia_primaDTO materia = new Materia_primaDTO();
        materia.setId_materia_prima(1L);
        materia.setNombre("Azucar");

        when(materiaPrimaService.obtenerPorId(1L)).thenReturn(materia);

        Materia_primaDTO resultado = materiaPrimaController.getById(1L);

        assertEquals(1L, resultado.getId_materia_prima());
        assertEquals("Azucar", resultado.getNombre());

        verify(materiaPrimaService).obtenerPorId(1L);
    }

    @Test
    void crearMateriaPrima() {
        Materia_primaDTO dto = new Materia_primaDTO();
        dto.setNombre("Azucar");
        dto.setFecha_recepcion(LocalDate.of(2026, 1, 10));
        dto.setEstado_aprobacion("Aprobada");
        dto.setId_provedor(2L);

        Materia_primaDTO guardada = new Materia_primaDTO();
        guardada.setId_materia_prima(1L);
        guardada.setNombre("Azucar");
        guardada.setFecha_recepcion(LocalDate.of(2026, 1, 10));
        guardada.setEstado_aprobacion("Aprobada");
        guardada.setId_provedor(2L);

        when(materiaPrimaService.guardar(dto)).thenReturn(guardada);

        Materia_primaDTO resultado = materiaPrimaController.create(dto);

        assertEquals(1L, resultado.getId_materia_prima());
        assertEquals("Azucar", resultado.getNombre());

        verify(materiaPrimaService).guardar(dto);
    }

    @Test
    void actualizarMateriaPrima() {
        Materia_primaDTO dto = new Materia_primaDTO();
        dto.setNombre("Azucar actualizada");
        dto.setFecha_recepcion(LocalDate.of(2026, 2, 10));
        dto.setEstado_aprobacion("Rechazada");
        dto.setId_provedor(3L);

        when(materiaPrimaService.actualizar(1L, dto)).thenReturn(dto);

        Materia_primaDTO resultado = materiaPrimaController.update(1L, dto);

        assertEquals("Azucar actualizada", resultado.getNombre());
        assertEquals("Rechazada", resultado.getEstado_aprobacion());

        verify(materiaPrimaService).actualizar(1L, dto);
    }

    @Test
    void eliminarMateriaPrima() {
        doNothing().when(materiaPrimaService).eliminar(1L);

        assertDoesNotThrow(() -> materiaPrimaController.delete(1L));

        verify(materiaPrimaService).eliminar(1L);
    }
}

