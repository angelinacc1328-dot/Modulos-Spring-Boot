package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.model.Provedor;
import com.sweetsugar.sweetsugar.repository.ProvedorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/provedor")

public class ProvedorController
{
    @Autowired
    private ProvedorRepository provedorRepository;



    @GetMapping
    public List<Provedor> getALL()
    {
        return provedorRepository.findAll();
    }



    @GetMapping("/{id}")
    public Provedor getById(@PathVariable Long id)
    {
        return provedorRepository.findById(id).orElse(null);
    }



    @PostMapping
    public Provedor create(@RequestBody Provedor provedor)
    {
        return provedorRepository.save(provedor);
    }



    @PutMapping("/{id}")
    public Provedor update (@PathVariable Long id, @RequestBody Provedor provedor)
    {
        provedor.setId_provedor(id);
        return provedorRepository.save(provedor);
    }



    @DeleteMapping("/{id}")
    public void delete (@PathVariable Long id)
    {
        provedorRepository.deleteById(id);
    }
}
