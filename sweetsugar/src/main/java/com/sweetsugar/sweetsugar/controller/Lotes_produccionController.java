package com.sweetsugar.sweetsugar.controller;
import com.sweetsugar.sweetsugar.dto.Lotes_produccionDTO;
//import org.springframework.beans.factory.annotation.Autowired;
import com.sweetsugar.sweetsugar.service.Lotes_produccionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://sweetsugar-front-end.vercel.app",
        "https://sweetsugar-front-end-git-main-angelina-28a2.vercel.app"
})
@RequestMapping("/api/lotes_produccion")

public class Lotes_produccionController
{
  //  @Autowired
    private final Lotes_produccionService lotes_produccionService;
    public Lotes_produccionController(Lotes_produccionService lotes_produccionService)
    {
        this.lotes_produccionService = lotes_produccionService;
    }


    @GetMapping
    public List<Lotes_produccionDTO> getALl()
    {
        return lotes_produccionService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Lotes_produccionDTO getById(@PathVariable Long id)
    {
        return lotes_produccionService.obtenerPorId(id);
    }

    @PostMapping
    public Lotes_produccionDTO create(@RequestBody Lotes_produccionDTO dto)
    {
        return lotes_produccionService.guardar(dto);
    }


    @PutMapping("/{id}")
    public Lotes_produccionDTO update(@PathVariable Long id,@RequestBody Lotes_produccionDTO dto)
    {
        return lotes_produccionService.actualizar(id , dto);
    }

    @DeleteMapping("/{id}")
    public void delete (@PathVariable Long id)
    {
        lotes_produccionService.eliminar(id);
    }
}
