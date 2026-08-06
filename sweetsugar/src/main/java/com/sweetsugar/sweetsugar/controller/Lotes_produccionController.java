package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.model.Lotes_produccion;
import com.sweetsugar.sweetsugar.repository.Lotes_produccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lotes_produccion")

public class Lotes_produccionController
{
    @Autowired
    private Lotes_produccionRepository lotes_ProduccionRepository;


    @GetMapping
    public List<Lotes_produccion> getALl()
    {
        return lotes_ProduccionRepository.findAll();
    }

    @GetMapping("/{id}")
    public Lotes_produccion getById(@PathVariable Long id)
    {
        return lotes_ProduccionRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Lotes_produccion create(@RequestBody Lotes_produccion lotes_produccion)
    {
        return lotes_ProduccionRepository.save(lotes_produccion);
    }


    @PutMapping("/{id}")
    public Lotes_produccion update(@PathVariable Long id,@RequestBody Lotes_produccion lotes_produccion)
    {
        lotes_produccion.setId_lote_produccion(id);
        return lotes_ProduccionRepository.save(lotes_produccion);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        lotes_ProduccionRepository.deleteById(id);
    }
}
