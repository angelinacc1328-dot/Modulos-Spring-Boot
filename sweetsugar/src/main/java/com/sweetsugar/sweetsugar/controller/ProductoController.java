package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.model.Producto;

import com.sweetsugar.sweetsugar.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/producto")


public class ProductoController
{
    @Autowired
    private ProductoRepository productoRepository;



    @GetMapping
    public List<Producto> getALL()
    {
        return productoRepository.findAll();
    }



    @GetMapping("/{id}")
    public Producto getById(@PathVariable Long id)
    {
        return productoRepository.findById(id).orElse(null);
    }



    @PostMapping
    public Producto create(@RequestBody Producto producto)
    {
        return productoRepository.save(producto);
    }

    @PutMapping("/{id}")
    public Producto update(@PathVariable Long id, @RequestBody Producto producto)
    {
        producto.setId_producto(id);
        return productoRepository.save(producto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        productoRepository.deleteById(id);
    }

}
