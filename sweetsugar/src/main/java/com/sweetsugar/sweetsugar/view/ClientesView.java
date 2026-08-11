package com.sweetsugar.sweetsugar.view;


import com.sweetsugar.sweetsugar.model.Clientes;
import com.sweetsugar.sweetsugar.repository.ClientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

//controlador de vistas MVC

@Controller//indica que atendera peticiones del navegador y devolvera paginas html


public class ClientesView {
    @Autowired//le pide a spring que cree automaticamente el objeto del repositorio
    private ClientesRepository clientesRepository;



    @GetMapping("/view/clientes")// se ejecuta el metodo y nos permitira ver el listado de clientes
    public String lista(Model model)
    {
        model.addAttribute("clientes", clientesRepository.findAll());//el modelo recibira atributos, obtiene todos los clientes
        //y los guarda en el model y html recorre la lista
        return "clientes/list";
    }



    @GetMapping("/view/clientes/form") //ruta que lleva a el formulario
    public String form (Model model)//el model envia info desde java a el html
    {
    model.addAttribute("clientes", new Clientes());//recibe un nuevo modelo que agrega y edita clientes, objetos vacios para que thymealf llene campos
        return "clientes/form";

    }


    @PostMapping("/view/clientes/save")
      public String save (@ModelAttribute Clientes clientes, RedirectAttributes ra)   //para guardar los atributos de clientes
    {
      clientesRepository.save(clientes);
      ra.addAttribute("message","cliente creado con exito");
      return "redirect:/view/clientes/form";
    }


    @GetMapping("/view/clientes/update/{id}")
     public String update(@PathVariable Long id,Model model)
    {
     Clientes clientes = clientesRepository.findById(id).orElse(null);
     model.addAttribute("clientes",clientes);//el formulario recibe un cliente existente
     return "clientes/form";
    }



   @PostMapping("/view/clientes/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra)
   {
        clientesRepository.deleteById(id);
        ra.addAttribute("message" ,"cliente eliminado con exito");
        return "redirect:/view/clientes";
   }

}