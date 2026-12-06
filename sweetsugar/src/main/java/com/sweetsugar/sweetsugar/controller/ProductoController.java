package com.sweetsugar.sweetsugar.controller;
import com.sweetsugar.sweetsugar.dto.ProductoDTO;
//import org.springframework.beans.factory.annotation.Autowired;
import com.sweetsugar.sweetsugar.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://sweetsugar-front-end.vercel.app",
        "https://sweetsugar-front-end-git-main-angelina-28a2.vercel.app"
})
@RequestMapping("/api/producto")


public class ProductoController
{
   // @Autowired
    private final ProductoService productoService;
    public ProductoController(ProductoService productoService)
    {
        this.productoService = productoService;
    }


    @GetMapping
    public List<ProductoDTO> getALL()
    {
        return productoService.obtenerTodos();
    }



    @GetMapping("/{id}")
    public ProductoDTO getById(@PathVariable Long id)
    {
        return productoService.obtenerPorId(id);
    }



    @PostMapping
    public ProductoDTO create(@RequestBody ProductoDTO dto)
    {
        return productoService.guardar(dto);
    }

    @PutMapping("/{id}")
    public ProductoDTO update(@PathVariable Long id, @RequestBody ProductoDTO dto)
    {
        return productoService.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        productoService.eliminar(id);
    }

}
