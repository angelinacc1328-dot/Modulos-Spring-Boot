
package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.dto.EmpleadoDTO;
import com.sweetsugar.sweetsugar.service.EmpleadoService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmpleadoControllerTest {

    @Mock
    private EmpleadoService empleadoService;

    @InjectMocks
    private EmpleadoController empleadoController;

    @Test
    void obtenerTodosLosEmpleados() {
        EmpleadoDTO empleado = new EmpleadoDTO();
        empleado.setId_empleado(1L);
        empleado.setNombre("Carlos");
        empleado.setCargo("Operario");
        empleado.setArea("Produccion");

        when(empleadoService.obtenerTodos()).thenReturn(List.of(empleado));

        List<EmpleadoDTO> resultado = empleadoController.getALL();

        assertEquals(1, resultado.size());
        assertEquals("Carlos", resultado.get(0).getNombre());

        verify(empleadoService).obtenerTodos();
    }

    @Test
    void obtenerEmpleadoPorId() {
        EmpleadoDTO empleado = new EmpleadoDTO();
        empleado.setId_empleado(1L);
        empleado.setNombre("Carlos");

        when(empleadoService.obtenerPorId(1L)).thenReturn(empleado);

        EmpleadoDTO resultado = empleadoController.getById(1L);

        assertEquals(1L, resultado.getId_empleado());
        assertEquals("Carlos", resultado.getNombre());

        verify(empleadoService).obtenerPorId(1L);
    }

    @Test
    void crearEmpleado() {
        EmpleadoDTO dto = new EmpleadoDTO();
        dto.setNombre("Carlos");
        dto.setCargo("Operario");
        dto.setArea("Produccion");

        EmpleadoDTO guardado = new EmpleadoDTO();
        guardado.setId_empleado(1L);
        guardado.setNombre("Carlos");
        guardado.setCargo("Operario");
        guardado.setArea("Produccion");

        when(empleadoService.guardar(dto)).thenReturn(guardado);

        EmpleadoDTO resultado = empleadoController.create(dto);

        assertEquals(1L, resultado.getId_empleado());
        assertEquals("Carlos", resultado.getNombre());

        verify(empleadoService).guardar(dto);
    }

    @Test
    void actualizarEmpleado() {
        EmpleadoDTO dto = new EmpleadoDTO();
        dto.setNombre("Carlos Actualizado");
        dto.setCargo("Supervisor");
        dto.setArea("Calidad");

        when(empleadoService.actualizar(1L, dto)).thenReturn(dto);

        EmpleadoDTO resultado = empleadoController.update(1L, dto);

        assertEquals("Carlos Actualizado", resultado.getNombre());
        assertEquals("Supervisor", resultado.getCargo());
        assertEquals("Calidad", resultado.getArea());

        verify(empleadoService).actualizar(1L, dto);
    }

    @Test
    void eliminarEmpleado() {
        doNothing().when(empleadoService).eliminar(1L);

        assertDoesNotThrow(() -> empleadoController.delete(1L));

        verify(empleadoService).eliminar(1L);
    }
}
