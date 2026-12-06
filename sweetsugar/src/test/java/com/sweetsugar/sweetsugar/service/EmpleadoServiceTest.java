
package com.sweetsugar.sweetsugar.service;

import com.sweetsugar.sweetsugar.dto.EmpleadoDTO;
import com.sweetsugar.sweetsugar.mapper.EmpleadoMapper;
import com.sweetsugar.sweetsugar.model.Empleado;
import com.sweetsugar.sweetsugar.repository.EmpleadoRepository;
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
class EmpleadoServiceTest {

    @Mock
    private EmpleadoRepository empleadoRepository;

    @Mock
    private EmpleadoMapper empleadoMapper;

    @InjectMocks
    private EmpleadoService empleadoService;

    @Test
    void obtenerTodos() {
        Empleado empleado = new Empleado();
        EmpleadoDTO dto = new EmpleadoDTO();

        when(empleadoRepository.findAll()).thenReturn(List.of(empleado));
        when(empleadoMapper.toDTO(empleado)).thenReturn(dto);

        List<EmpleadoDTO> resultado = empleadoService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals(dto, resultado.get(0));
        verify(empleadoRepository).findAll();
        verify(empleadoMapper).toDTO(empleado);
    }

    @Test
    void obtenerPorId() {
        Empleado empleado = new Empleado();
        EmpleadoDTO dto = new EmpleadoDTO();

        when(empleadoRepository.findById(1L)).thenReturn(Optional.of(empleado));
        when(empleadoMapper.toDTO(empleado)).thenReturn(dto);

        EmpleadoDTO resultado = empleadoService.obtenerPorId(1L);

        assertEquals(dto, resultado);
    }

    @Test
    void obtenerPorIdNoExistente() {
        when(empleadoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> empleadoService.obtenerPorId(99L));
    }

    @Test
    void guardar() {
        EmpleadoDTO dto = new EmpleadoDTO();
        Empleado empleado = new Empleado();

        when(empleadoMapper.toEntity(dto)).thenReturn(empleado);
        when(empleadoMapper.toDTO(empleado)).thenReturn(dto);

        EmpleadoDTO resultado = empleadoService.guardar(dto);

        assertEquals(dto, resultado);
        verify(empleadoRepository).save(empleado);
    }

    @Test
    void actualizar() {
        Empleado empleado = new Empleado();
        EmpleadoDTO dto = new EmpleadoDTO();

        dto.setNombre("Perla");
        dto.setCargo("Operaria");
        dto.setArea("Producción");

        when(empleadoRepository.findById(1L)).thenReturn(Optional.of(empleado));
        when(empleadoRepository.save(empleado)).thenReturn(empleado);
        when(empleadoMapper.toDTO(empleado)).thenReturn(dto);

        EmpleadoDTO resultado = empleadoService.actualizar(1L, dto);

        assertEquals("Perla", empleado.getNombre());
        assertEquals("Operaria", empleado.getCargo());
        assertEquals("Producción", empleado.getArea());
        assertEquals(dto, resultado);
    }

    @Test
    void actualizarNoExistente() {
        EmpleadoDTO dto = new EmpleadoDTO();

        when(empleadoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> empleadoService.actualizar(99L, dto));
    }

    @Test
    void eliminar() {
        when(empleadoRepository.existsById(1L)).thenReturn(true);

        empleadoService.eliminar(1L);

        verify(empleadoRepository).deleteById(1L);
    }

    @Test
    void eliminarNoExistente() {
        when(empleadoRepository.existsById(99L)).thenReturn(false);

        assertThrows(RuntimeException.class,
                () -> empleadoService.eliminar(99L));

        verify(empleadoRepository, never()).deleteById(99L);
    }
}