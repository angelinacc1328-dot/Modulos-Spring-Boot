package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.model.Empleado;
import com.sweetsugar.sweetsugar.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleado")


public class EmpleadoController {
    @Autowired
    private EmpleadoRepository empleadoRepository;


    @GetMapping
    public List<Empleado> getALL()
    {
        return empleadoRepository.findAll();
    }



    @GetMapping("/{id}")
     public Empleado getById (@PathVariable Long id)
    {
        return empleadoRepository.findById(id).orElse(null);
    }


    @PostMapping
    public Empleado create(@RequestBody Empleado empleado)
    {
        return empleadoRepository.save(empleado);
    }



    @PutMapping("/{id}")
     public Empleado update(@PathVariable Long id, @RequestBody Empleado empleado)
    {
        empleado.setId_empleado(id);
        return empleadoRepository.save(empleado);
    }



    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        empleadoRepository.deleteById(id);
    }
}
