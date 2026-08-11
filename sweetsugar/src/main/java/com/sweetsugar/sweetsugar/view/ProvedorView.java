package com.sweetsugar.sweetsugar.view;
import com.sweetsugar.sweetsugar.model.Provedor;
import com.sweetsugar.sweetsugar.repository.ProvedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller


public class ProvedorView
{
    @Autowired
    private ProvedorRepository provedorRepository;


    @GetMapping("/view/provedor")
    public String list (Model model)
    {
        model.addAttribute("provedor", provedorRepository.findAll());
        return "provedor/list";
    }



    @GetMapping("/view/provedor/form")
    public String form (Model model)
    {
        model.addAttribute("provedor", new ProductoView());
        return "provedor/form";
    }



    @PostMapping("/view/provedor/save")
    public String save (@ModelAttribute Provedor provedor, RedirectAttributes ra)
    {
        provedorRepository.save(provedor);
        ra.addAttribute("message" ,"provedor guardado con exito");
        return "redirect:/view/provedor/form";
    }

    @GetMapping("/view/provedor/update/{id}")
    public String update (@PathVariable Long id, Model model)
    {
        Provedor provedor = provedorRepository.findById(id).orElse(null);
        model.addAttribute("provedor", provedor);
        return "provedor/form";

    }

    @PostMapping("/view/provedor/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra)
    {
        provedorRepository.deleteById(id);
        ra.addAttribute("message", "provedor eliminado con exito");
        return "provedor/form";
    }
}
