package com.sweetsugar.sweetsugar.controller;
import com.sweetsugar.sweetsugar.dto.Materia_primaDTO;
//import org.springframework.beans.factory.annotation.Autowired;
import com.sweetsugar.sweetsugar.service.Materia_primaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://sweetsugar-front-end.vercel.app",
        "https://sweetsugar-front-end-git-main-angelina-28a2.vercel.app"
})
@RequestMapping("/api/materia_prima")


public class Materia_primaController
{
   // @Autowired
    private Materia_primaService materia_primaService;
    public Materia_primaController(Materia_primaService materia_primaService)
    {
        this.materia_primaService = materia_primaService;
    }


    @GetMapping
    public List<Materia_primaDTO> getALL()
    {
       return materia_primaService.obtenerTodos();
    }



    @GetMapping("/{id}")
    public Materia_primaDTO getById(@PathVariable Long id)
    {
        return materia_primaService.obtenerPorId(id);
    }



    @PostMapping
    public Materia_primaDTO create(@RequestBody Materia_primaDTO dto)
    {
        return materia_primaService.guardar(dto);
    }



    @PutMapping("/{id}")
    public Materia_primaDTO update (@PathVariable Long id,@RequestBody Materia_primaDTO dto)
    {
        return materia_primaService.actualizar(id ,dto);
    }



    @DeleteMapping("/{id}")
    public void  delete (@PathVariable Long id)
    {
        materia_primaService.eliminar(id);
    }

}
