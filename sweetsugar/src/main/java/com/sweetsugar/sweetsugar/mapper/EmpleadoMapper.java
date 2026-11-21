package com.sweetsugar.sweetsugar.mapper;
import com.sweetsugar.sweetsugar.dto.EmpleadoDTO;
import com.sweetsugar.sweetsugar.model.Empleado;
import org.springframework.stereotype.Component;

@Component

public class EmpleadoMapper
{
    public EmpleadoDTO toDTO (Empleado empleado)
    {
        EmpleadoDTO dto = new EmpleadoDTO();

        dto.setId_empleado(empleado.getId_empleado());
        dto.setNombre(empleado.getNombre());
        dto.setCargo(empleado.getCargo());
        dto.setArea(empleado.getArea());
        return dto;
    }

    public Empleado toEntity (EmpleadoDTO dto)
    {
        Empleado empleado = new Empleado();

        empleado.setId_empleado(dto.getId_empleado());
        empleado.setNombre(dto.getNombre());
        empleado.setCargo(dto.getCargo());
        empleado.setArea(dto.getArea());
        return empleado;
    }
}
