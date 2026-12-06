
package com.sweetsugar.sweetsugar.service;

import com.sweetsugar.sweetsugar.dto.ClientesDTO;
import com.sweetsugar.sweetsugar.mapper.ClientesMapper;
import com.sweetsugar.sweetsugar.model.Clientes;
import com.sweetsugar.sweetsugar.repository.ClientesRepository;

import org.junit.jupiter.api.BeforeEach;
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
class ClientesServiceTest {

    @Mock
    private ClientesRepository clientesRepository;

    @Mock
    private ClientesMapper clientesMapper;

    @InjectMocks
    private ClientesService clientesService;

    private Clientes cliente;
    private ClientesDTO dto;

    @BeforeEach
    void configurar() {
        cliente = new Clientes();
        cliente.setId_cliente(1L);
        cliente.setNombre("María");
        cliente.setTelefono("3001234567");
        cliente.setDireccion("Bogotá");

        dto = new ClientesDTO(
                1L,
                "María",
                "3001234567",
                "Bogotá"
        );
    }

    @Test
    void obtenerTodosDebeRetornarListaDeClientes() {
        when(clientesRepository.findAll()).thenReturn(List.of(cliente));
        when(clientesMapper.toDTO(cliente)).thenReturn(dto);

        List<ClientesDTO> resultado = clientesService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals("María", resultado.get(0).getNombre());

        verify(clientesRepository).findAll();
        verify(clientesMapper).toDTO(cliente);
    }

    @Test
    void obtenerPorIdDebeRetornarClienteCuandoExiste() {
        when(clientesRepository.findById(1L))
                .thenReturn(Optional.of(cliente));

        when(clientesMapper.toDTO(cliente))
                .thenReturn(dto);

        ClientesDTO resultado = clientesService.obtenerPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId_cliente());
        assertEquals("María", resultado.getNombre());

        verify(clientesRepository).findById(1L);
        verify(clientesMapper).toDTO(cliente);
    }

    @Test
    void obtenerPorIdDebeLanzarExcepcionCuandoNoExiste() {
        when(clientesRepository.findById(99L))
                .thenReturn(Optional.empty());

        RuntimeException excepcion = assertThrows(
                RuntimeException.class,
                () -> clientesService.obtenerPorId(99L)
        );

        assertEquals("cliente no encontrado", excepcion.getMessage());

        verify(clientesRepository).findById(99L);
        verify(clientesMapper, never()).toDTO(any());
    }


    @Test
    void guardarDebeRegistrarCliente() {
        when(clientesMapper.toEntity(dto)).thenReturn(cliente);
        when(clientesRepository.save(cliente)).thenReturn(cliente);
        when(clientesMapper.toDTO(cliente)).thenReturn(dto);

        ClientesDTO resultado = clientesService.guardar(dto);

        assertNotNull(resultado);
        assertEquals("María", resultado.getNombre());
        assertEquals("3001234567", resultado.getTelefono());
        assertEquals("Bogotá", resultado.getDireccion());

        verify(clientesMapper).toEntity(dto);
        verify(clientesRepository).save(cliente);
        verify(clientesMapper).toDTO(cliente);
    }

    @Test
    void actualizarDebeModificarClienteExistente() {
        ClientesDTO dtoActualizado = new ClientesDTO(
                1L,
                "María López",
                "3119876543",
                "Medellín"
        );

        when(clientesRepository.findById(1L))
                .thenReturn(Optional.of(cliente));

        when(clientesRepository.save(cliente))
                .thenReturn(cliente);

        when(clientesMapper.toDTO(cliente))
                .thenReturn(dtoActualizado);

        ClientesDTO resultado = clientesService.actualizar(1L, dtoActualizado);

        assertEquals("María López", resultado.getNombre());
        assertEquals("3119876543", resultado.getTelefono());
        assertEquals("Medellín", resultado.getDireccion());

        verify(clientesRepository).findById(1L);
        verify(clientesRepository).save(cliente);
        verify(clientesMapper).toDTO(cliente);
    }

    @Test
    void eliminarDebeBorrarClienteCuandoExiste() {
        when(clientesRepository.existsById(1L))
                .thenReturn(true);

        assertDoesNotThrow(() -> clientesService.eliminar(1L));

        verify(clientesRepository).existsById(1L);
        verify(clientesRepository).deleteById(1L);
    }


}