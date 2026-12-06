
package com.sweetsugar.sweetsugar.mapper;

import com.sweetsugar.sweetsugar.dto.EmpleadoDTO;
import com.sweetsugar.sweetsugar.model.Empleado;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmpleadoMapperTest {

    private final EmpleadoMapper mapper = new EmpleadoMapper();

    @Test
    void convertirEmpleadoADTO() {

        Empleado empleado = new Empleado();
        empleado.setId_empleado(1L);
        empleado.setNombre("Perla");
        empleado.setCargo("Supervisora");
        empleado.setArea("Producción");

        EmpleadoDTO dto = mapper.toDTO(empleado);

        assertEquals(1L, dto.getId_empleado());
        assertEquals("Perla", dto.getNombre());
        assertEquals("Supervisora", dto.getCargo());
        assertEquals("Producción", dto.getArea());
    }

    @Test
    void convertirDTOAEmpleado() {

        EmpleadoDTO dto = new EmpleadoDTO();
        dto.setId_empleado(2L);
        dto.setNombre("Carlos");
        dto.setCargo("Operario");
        dto.setArea("Calidad");

        Empleado empleado = mapper.toEntity(dto);

        assertEquals(2L, empleado.getId_empleado());
        assertEquals("Carlos", empleado.getNombre());
        assertEquals("Operario", empleado.getCargo());
        assertEquals("Calidad", empleado.getArea());
    }
}

