package com.sweetsugar.sweetsugar.view;

import com.sweetsugar.sweetsugar.model.Materia_prima;
import com.sweetsugar.sweetsugar.repository.Materia_primaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller


public class Materia_primaView
{
    @Autowired
    private Materia_primaRepository materia_primaRepository;



    @GetMapping("/view/materia_prima")
    public String list (Model model)
    {
        model.addAttribute("materia_prima", materia_primaRepository.findAll());
        return "materia_prima/list";
    }




    @GetMapping("/view/materia_prima/form")
    public String form (Model model)
    {
        model.addAttribute("materia_prima", new Materia_primaView());
        return "materia_prima/form";
    }



    @PostMapping("/view/materia_prima/save")
    public String save(@ModelAttribute Materia_prima materia_prima, RedirectAttributes ra)
    {
        materia_primaRepository.save(materia_prima);
        ra.addAttribute("message", "materia prima guardada con exito");
        return "redirect:/view/materia_prima/form";
    }



    @GetMapping("/view/materia_prima/update/{id}")
    public String update(@PathVariable Long id,Model model)
    {
        Materia_prima materia_prima = materia_primaRepository.findById(id).orElse(null);
        model.addAttribute("materia_prima", materia_prima);
        return "materia_prima/form";
    }



    @PostMapping("/view/materia_prima/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra)
    {
        materia_primaRepository.deleteById(id);
        ra.addAttribute("message", "materia prima eliminada con exito");
        return "materia_prima/form";
    }

}
