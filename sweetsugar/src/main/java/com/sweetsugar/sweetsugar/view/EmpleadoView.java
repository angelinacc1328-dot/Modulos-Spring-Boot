package com.sweetsugar.sweetsugar.view;

import com.sweetsugar.sweetsugar.model.Empleado;
import com.sweetsugar.sweetsugar.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller


public class EmpleadoView
{
    @Autowired
    private EmpleadoRepository empleadoRepository;




    @GetMapping("/view/empleado")
    public String list(Model model)
    {
        model.addAttribute("empleado" , empleadoRepository.findAll());
        return "empleado/list";
    }




    @GetMapping("/view/empleado/form")
    public String form(Model model)
    {
        model.addAttribute("empleado", new Empleado());
        return "empleado/form";
    }




    @PostMapping("/view/empleado/save")
    public String save (@ModelAttribute Empleado empleado, RedirectAttributes ra)
    {
        empleadoRepository.save(empleado);
        ra.addAttribute("message","empleado guardado con exito");
        return "redirect:/view/empleado";
    }




    @GetMapping("/view/empleado/update/{id}")
    public String update (@PathVariable Long id,Model model)
    {
        Empleado empleado= empleadoRepository.findById(id).orElse(null);
        model.addAttribute("empleado", empleado);
        return "empleado/form";
    }




    @PostMapping("/view/empleado/delete/{id}")
      public String delete(@PathVariable Long id,RedirectAttributes ra)
    {
        empleadoRepository.deleteById(id);
        ra.addAttribute("message ", "empleado eliminado con exito");
        return "redirect:/view/empleado";
    }
}
