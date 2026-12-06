
package com.sweetsugar.sweetsugar.service;

import com.sweetsugar.sweetsugar.dto.ProvedorDTO;
import com.sweetsugar.sweetsugar.mapper.ProvedorMapper;
import com.sweetsugar.sweetsugar.model.Provedor;
import com.sweetsugar.sweetsugar.repository.ProvedorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProvedorServiceTest {

    @Mock
    private ProvedorRepository provedorRepository;

    @Mock
    private ProvedorMapper provedorMapper;

    @InjectMocks
    private ProvedorService provedorService;

    @Test
    void obtenerTodos() {
        Provedor provedor = new Provedor();
        ProvedorDTO dto = new ProvedorDTO();

        when(provedorRepository.findAll()).thenReturn(List.of(provedor));
        when(provedorMapper.toDTO(provedor)).thenReturn(dto);

        List<ProvedorDTO> resultado = provedorService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals(dto, resultado.get(0));
        verify(provedorRepository).findAll();
    }

    @Test
    void obtenerPorId() {
        Provedor provedor = new Provedor();
        ProvedorDTO dto = new ProvedorDTO();

        when(provedorRepository.findById(1L)).thenReturn(Optional.of(provedor));
        when(provedorMapper.toDTO(provedor)).thenReturn(dto);

        ProvedorDTO resultado = provedorService.obtenerPorId(1L);

        assertEquals(dto, resultado);
    }

    @Test
    void obtenerPorIdNoExistente() {
        when(provedorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> provedorService.obtenerPorId(99L));
    }

    @Test
    void guardar() {
        ProvedorDTO dto = new ProvedorDTO();
        Provedor provedor = new Provedor();

        when(provedorMapper.toEntity(dto)).thenReturn(provedor);
        when(provedorMapper.toDTO(provedor)).thenReturn(dto);

        ProvedorDTO resultado = provedorService.guardar(dto);

        assertEquals(dto, resultado);
        verify(provedorRepository).save(provedor);
    }

    @Test
    void actualizar() {
        Provedor provedor = new Provedor();
        ProvedorDTO dto = new ProvedorDTO();

        dto.setNombre("Proveedor prueba");
        dto.setContacto("3001234567");
        dto.setCertificaciones("Certificado INVIMA");

        when(provedorRepository.findById(1L)).thenReturn(Optional.of(provedor));
        when(provedorRepository.save(provedor)).thenReturn(provedor);
        when(provedorMapper.toDTO(provedor)).thenReturn(dto);

        ProvedorDTO resultado = provedorService.actualizar(1L, dto);

        assertEquals("Proveedor prueba", provedor.getNombre());
        assertEquals("3001234567", provedor.getContacto());
        assertEquals("Certificado INVIMA", provedor.getCertificaciones());
        assertEquals(dto, resultado);
    }

    @Test
    void actualizarNoExistente() {
        ProvedorDTO dto = new ProvedorDTO();

        when(provedorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> provedorService.actualizar(99L, dto));
    }

    @Test
    void eliminar() {
        when(provedorRepository.existsById(1L)).thenReturn(true);

        provedorService.eliminar(1L);

        verify(provedorRepository).deleteById(1L);
    }

    @Test
    void eliminarNoExistente() {
        when(provedorRepository.existsById(99L)).thenReturn(false);

        ResponseStatusException excepcion = assertThrows(
                ResponseStatusException.class,
                () -> provedorService.eliminar(99L)
        );

        assertEquals(HttpStatus.NOT_FOUND, excepcion.getStatusCode());
        verify(provedorRepository, never()).deleteById(99L);
    }

    @Test
    void eliminarConMateriasPrimasAsociadas() {
        when(provedorRepository.existsById(1L)).thenReturn(true);

        doThrow(new DataIntegrityViolationException("Error de integridad"))
                .when(provedorRepository).deleteById(1L);

        ResponseStatusException excepcion = assertThrows(
                ResponseStatusException.class,
                () -> provedorService.eliminar(1L)
        );

        assertEquals(HttpStatus.CONFLICT, excepcion.getStatusCode());
    }
}
