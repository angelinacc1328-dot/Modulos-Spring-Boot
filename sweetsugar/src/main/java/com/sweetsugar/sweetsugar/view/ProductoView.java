package com.sweetsugar.sweetsugar.view;

import com.sweetsugar.sweetsugar.model.Producto;
import com.sweetsugar.sweetsugar.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller



public class ProductoView
{
    @Autowired
    private ProductoRepository productoRepository;




    @GetMapping("/view/producto")
    public String list (Model model)
    {
        model.addAttribute("producto", productoRepository.findAll());
        return "producto/list";
    }




    @GetMapping("/view/producto/form")
    public String form (Model model)
    {
        model.addAttribute("producto", new ProductoView());
        return "producto/form";
    }



    @PostMapping("/view/producto/save")
        public String save(@ModelAttribute Producto producto, RedirectAttributes ra)
    {
        productoRepository.save(producto);
        ra.addAttribute("message", "producto guardado con exito");
        return "redirect:/view/producto/form";
    }




     @GetMapping("/view/producto/update/{id}")
     public String update(@PathVariable Long id, Model model)
     {
        Producto producto = productoRepository.findById(id).orElse(null);
        model.addAttribute("producto", producto);
        return "producto/form";
    }



    @PostMapping("/view/producto/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra)
    {
        productoRepository.deleteById(id);
        ra.addAttribute("message", "producto eliminado correctamente");
        return "producto/form";

    }
}
