package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.model.Materia_prima;
import com.sweetsugar.sweetsugar.repository.Materia_primaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materia_prima")


public class Materia_primaController
{
    @Autowired
    private Materia_primaRepository materia_primaRepository;


    @GetMapping
    public List<Materia_prima> getALL()
    {
       return materia_primaRepository.findAll();
    }



    @GetMapping("/{id}")
    public Materia_prima getById(@PathVariable Long id)
    {
        return materia_primaRepository.findById(id).orElse(null);
    }



    @PostMapping
    public Materia_prima create(@RequestBody Materia_prima materia_prima)
    {
        return materia_primaRepository.save(materia_prima);
    }



    @PutMapping("/{id}")
    public Materia_prima update (@PathVariable Long id,@RequestBody Materia_prima materia_prima)
    {
        materia_prima.setId_materia_prima(id);
        return materia_primaRepository.save(materia_prima);
    }



    @DeleteMapping("/{id}")
    public void  delete (@PathVariable Long id)
    {
        materia_primaRepository.deleteById(id);
    }

}
