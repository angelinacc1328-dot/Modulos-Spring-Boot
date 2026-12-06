
package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.dto.ClientesDTO;
import com.sweetsugar.sweetsugar.service.ClientesService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientesControllerTest {

    @Mock
    private ClientesService clientesService;

    @InjectMocks
    private ClientesController clientesController;

    @Test
    void obtenerTodosLosClientes() {
        ClientesDTO cliente = new ClientesDTO();
        cliente.setId_cliente(1L);
        cliente.setNombre("Ana");
        cliente.setTelefono("3001234567");
        cliente.setDireccion("Bogota");

        when(clientesService.obtenerTodos()).thenReturn(List.of(cliente));

        List<ClientesDTO> resultado = clientesController.getAll();

        assertEquals(1, resultado.size());
        assertEquals("Ana", resultado.get(0).getNombre());

        verify(clientesService).obtenerTodos();
    }

    @Test
    void obtenerClientePorId() {
        ClientesDTO cliente = new ClientesDTO();
        cliente.setId_cliente(1L);
        cliente.setNombre("Ana");

        when(clientesService.obtenerPorId(1L)).thenReturn(cliente);

        ClientesDTO resultado = clientesController.getById(1L);

        assertEquals("Ana", resultado.getNombre());
        assertEquals(1L, resultado.getId_cliente());

        verify(clientesService).obtenerPorId(1L);
    }

    @Test
    void crearCliente() {
        ClientesDTO dto = new ClientesDTO();
        dto.setNombre("Ana");
        dto.setTelefono("3001234567");
        dto.setDireccion("Bogota");

        ClientesDTO guardado = new ClientesDTO();
        guardado.setId_cliente(1L);
        guardado.setNombre("Ana");
        guardado.setTelefono("3001234567");
        guardado.setDireccion("Bogota");

        when(clientesService.guardar(dto)).thenReturn(guardado);

        ClientesDTO resultado = clientesController.create(dto);

        assertEquals(1L, resultado.getId_cliente());
        assertEquals("Ana", resultado.getNombre());

        verify(clientesService).guardar(dto);
    }

    @Test
    void actualizarCliente() {
        ClientesDTO dto = new ClientesDTO();
        dto.setNombre("Ana Actualizada");
        dto.setTelefono("3111234567");
        dto.setDireccion("Soacha");

        when(clientesService.actualizar(1L, dto)).thenReturn(dto);

        ClientesDTO resultado = clientesController.update(1L, dto);

        assertEquals("Ana Actualizada", resultado.getNombre());
        assertEquals("Soacha", resultado.getDireccion());

        verify(clientesService).actualizar(1L, dto);
    }

    @Test
    void eliminarCliente() {
        doNothing().when(clientesService).eliminar(1L);

        assertDoesNotThrow(() -> clientesController.delete(1L));

        verify(clientesService).eliminar(1L);
    }
}
