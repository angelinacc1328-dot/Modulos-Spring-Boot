
package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.dto.ProvedorDTO;
import com.sweetsugar.sweetsugar.service.ProvedorService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProvedorControllerTest {

    @Mock
    private ProvedorService provedorService;

    @InjectMocks
    private ProvedorController provedorController;

    @Test
    void obtenerTodosLosProvedores() {
        ProvedorDTO provedor = new ProvedorDTO();
        provedor.setId_provedor(1L);
        provedor.setNombre("Dulces del Valle");
        provedor.setContacto("3001234567");
        provedor.setCertificaciones("ISO 9001");

        when(provedorService.obtenerTodos()).thenReturn(List.of(provedor));

        List<ProvedorDTO> resultado = provedorController.getALL();

        assertEquals(1, resultado.size());
        assertEquals("Dulces del Valle", resultado.get(0).getNombre());

        verify(provedorService).obtenerTodos();
    }

    @Test
    void obtenerProvedorPorId() {
        ProvedorDTO provedor = new ProvedorDTO();
        provedor.setId_provedor(1L);
        provedor.setNombre("Dulces del Valle");

        when(provedorService.obtenerPorId(1L)).thenReturn(provedor);

        ProvedorDTO resultado = provedorController.getById(1L);

        assertEquals(1L, resultado.getId_provedor());
        assertEquals("Dulces del Valle", resultado.getNombre());

        verify(provedorService).obtenerPorId(1L);
    }

    @Test
    void crearProvedor() {
        ProvedorDTO dto = new ProvedorDTO();
        dto.setNombre("Dulces del Valle");
        dto.setContacto("3001234567");
        dto.setCertificaciones("ISO 9001");

        ProvedorDTO guardado = new ProvedorDTO();
        guardado.setId_provedor(1L);
        guardado.setNombre("Dulces del Valle");
        guardado.setContacto("3001234567");
        guardado.setCertificaciones("ISO 9001");

        when(provedorService.guardar(dto)).thenReturn(guardado);

        ProvedorDTO resultado = provedorController.create(dto);

        assertEquals(1L, resultado.getId_provedor());
        assertEquals("Dulces del Valle", resultado.getNombre());

        verify(provedorService).guardar(dto);
    }

    @Test
    void actualizarProvedor() {
        ProvedorDTO dto = new ProvedorDTO();
        dto.setNombre("Proveedor actualizado");
        dto.setContacto("3111234567");
        dto.setCertificaciones("ISO 22000");

        when(provedorService.actualizar(1L, dto)).thenReturn(dto);

        ProvedorDTO resultado = provedorController.update(1L, dto);

        assertEquals("Proveedor actualizado", resultado.getNombre());
        assertEquals("ISO 22000", resultado.getCertificaciones());

        verify(provedorService).actualizar(1L, dto);
    }

    @Test
    void eliminarProvedor() {
        doNothing().when(provedorService).eliminar(1L);

        assertDoesNotThrow(() -> provedorController.delete(1L));

        verify(provedorService).eliminar(1L);
    }
}
