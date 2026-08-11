package com.sweetsugar.sweetsugar.view;

import com.sweetsugar.sweetsugar.model.Empleado;
import com.sweetsugar.sweetsugar.model.Lotes_produccion;
import com.sweetsugar.sweetsugar.repository.Lotes_produccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;



@Controller

public class Lotes_produccionView
{
    @Autowired
    private Lotes_produccionRepository lotes_produccionRepository;




    @GetMapping("/view/lotes_produccion")
    public String list (Model model)
    {
        model.addAttribute("lotes_produccion",lotes_produccionRepository.findAll());
        return "lotes_produccion/list";
    }




    @GetMapping("/view/lotes_produccion/form")
    public String form(Model model)
    {
        model.addAttribute("lotes_produccion", new Lotes_produccionView());
        return "lotes_produccion/form";
    }




    @PostMapping("/view/lotes_produccion/save")
    public String save(@ModelAttribute Lotes_produccion lotes_produccion, RedirectAttributes ra)
    {
        lotes_produccionRepository.save(lotes_produccion);
        ra.addAttribute("message","lote de produccion guardado con exito");
        return "redirect:/view/lotes_produccion/form";
    }





    @GetMapping("view/lotes_produccion/update/{id}")
     public String update(@PathVariable Long id, Model model)
    {
        Lotes_produccion lotes_produccion = lotes_produccionRepository.findById(id).orElse(null);
        model.addAttribute("lotes_produccion",lotes_produccion);
        return "lotes_produccion/form";
    }

    @PostMapping("view/lotes_produccion/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra)
    {
        lotes_produccionRepository.deleteById(id);
        ra.addAttribute("message","lote de produccion eliminado con exito;");
        return "lotes_produccion/form";
    }
}
