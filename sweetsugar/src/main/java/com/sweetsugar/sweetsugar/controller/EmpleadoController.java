package com.sweetsugar.sweetsugar.controller;
import com.sweetsugar.sweetsugar.dto.EmpleadoDTO;
import com.sweetsugar.sweetsugar.service.EmpleadoService;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://sweetsugar-front-end.vercel.app",
        "https://sweetsugar-front-end-git-main-angelina-28a2.vercel.app"
})
@RequestMapping("/api/empleado")


public class EmpleadoController {
   // @Autowired
    private final EmpleadoService empleadoService;
    public EmpleadoController(EmpleadoService empleadoService)
    {
        this.empleadoService = empleadoService;
    }


    @GetMapping
    public List<EmpleadoDTO> getALL()
    {
        return empleadoService.obtenerTodos();
    }



    @GetMapping("/{id}")
     public EmpleadoDTO getById (@PathVariable Long id)
    {
        return empleadoService.obtenerPorId(id);
    }


    @PostMapping
    public EmpleadoDTO create(@RequestBody EmpleadoDTO dto)
    {
        return empleadoService.guardar(dto);
    }



    @PutMapping("/{id}")
     public EmpleadoDTO update(@PathVariable Long id, @RequestBody EmpleadoDTO dto)
    {
        return empleadoService.actualizar(id , dto);
    }



    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        empleadoService.eliminar(id);
    }
}
