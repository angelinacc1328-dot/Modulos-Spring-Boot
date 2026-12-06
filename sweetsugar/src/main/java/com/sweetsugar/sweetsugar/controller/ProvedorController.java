package com.sweetsugar.sweetsugar.controller;
//import org.springframework.beans.factory.annotation.Autowired;
import com.sweetsugar.sweetsugar.dto.ProvedorDTO;
import com.sweetsugar.sweetsugar.service.ProvedorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://sweetsugar-front-end.vercel.app",
        "https://sweetsugar-front-end-git-main-angelina-28a2.vercel.app"
})
@RequestMapping("/api/provedor")

public class ProvedorController
{
    //@Autowired
    private final ProvedorService provedorService;
    public ProvedorController(ProvedorService provedorService)
    {
        this.provedorService = provedorService;
    }


    @GetMapping
    public List<ProvedorDTO> getALL()
    {
        return provedorService.obtenerTodos();
    }



    @GetMapping("/{id}")
    public ProvedorDTO  getById(@PathVariable Long id)
    {
        return provedorService.obtenerPorId(id);
    }



    @PostMapping
    public ProvedorDTO create(@RequestBody ProvedorDTO dto)
    {
        return provedorService.guardar(dto);
    }



    @PutMapping("/{id}")
    public ProvedorDTO update (@PathVariable Long id, @RequestBody ProvedorDTO dto)
    {
        return provedorService.actualizar(id, dto);
    }



    @DeleteMapping("/{id}")
    public void delete (@PathVariable Long id)
    {
        provedorService.eliminar(id);
    }
}
