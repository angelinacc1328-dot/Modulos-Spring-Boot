package com.sweetsugar.sweetsugar.service;
import com.sweetsugar.sweetsugar.dto.EmpleadoDTO;
import com.sweetsugar.sweetsugar.mapper.EmpleadoMapper;
import com.sweetsugar.sweetsugar.model.Empleado;
import com.sweetsugar.sweetsugar.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service

public class EmpleadoService
{
    private final EmpleadoRepository empleadoRepository;
    private final EmpleadoMapper empleadoMapper;


    public EmpleadoService(EmpleadoRepository empleadoRepository, EmpleadoMapper
                           empleadoMapper){
        this.empleadoRepository = empleadoRepository;
        this.empleadoMapper = empleadoMapper;
    }


public List<EmpleadoDTO> obtenerTodos()
{
   List<Empleado> empleados  = empleadoRepository.findAll();
   List<EmpleadoDTO> resultado = new ArrayList<>();

   for(Empleado empleado : empleados)
   {
       resultado.add(empleadoMapper.toDTO(empleado));
   }
   return resultado;
}


    public EmpleadoDTO obtenerPorId(Long id)
    {
        Empleado empleado = empleadoRepository.findById(id).orElseThrow(()-> new RuntimeException("empleado no encontrado"));
        return empleadoMapper.toDTO(empleado);
    }


    public EmpleadoDTO guardar(EmpleadoDTO dto)
    {
        Empleado empleado = empleadoMapper.toEntity(dto);
        empleadoRepository.save(empleado);
        return empleadoMapper.toDTO(empleado);

    }

    public EmpleadoDTO actualizar(Long id,EmpleadoDTO dto)
    {
        Empleado empleadoExistente = empleadoRepository.findById(id).orElseThrow(() -> new RuntimeException("empleado no econtrado con id:" + id));
        empleadoExistente.setNombre(dto.getNombre());
        empleadoExistente.setCargo(dto.getCargo());
        empleadoExistente.setArea(dto.getArea());


        Empleado empleadoGuardado = empleadoRepository.save(empleadoExistente);
        return empleadoMapper.toDTO(empleadoGuardado);
    }

    public void eliminar (Long id)
    {
        if(!empleadoRepository.existsById(id))
        {
            throw new RuntimeException("empleado no encontrado con id:" + id);
        }
        empleadoRepository.deleteById(id);
    }
}
