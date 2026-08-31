package com.sweetsugar.sweetsugar.view;

import com.sweetsugar.sweetsugar.model.Empleado;
import com.sweetsugar.sweetsugar.model.Lotes_produccion;
import com.sweetsugar.sweetsugar.model.Producto;
import com.sweetsugar.sweetsugar.model.Materia_prima;

import com.sweetsugar.sweetsugar.repository.Lotes_produccionRepository;
import com.sweetsugar.sweetsugar.repository.EmpleadoRepository;
import com.sweetsugar.sweetsugar.repository.ProductoRepository;
import com.sweetsugar.sweetsugar.repository.Materia_primaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class Lotes_produccionView {

    @Autowired
    private Lotes_produccionRepository lotes_produccionRepository;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private Materia_primaRepository materia_primaRepository;


    @GetMapping("/view/lotes_produccion")
    public String list(Model model) {

        model.addAttribute("lotes_produccion", lotes_produccionRepository.findAll());

        return "lotes_produccion/list";
    }


    @GetMapping("/view/lotes_produccion/form")
    public String form(Model model) {

        model.addAttribute("lotes_produccion", new Lotes_produccion());

        model.addAttribute("empleados", empleadoRepository.findAll());

        model.addAttribute("productos", productoRepository.findAll());

        model.addAttribute("materiasPrimas", materia_primaRepository.findAll());

        return "lotes_produccion/form";
    }




    @PostMapping("/view/lotes_produccion/save")
    public String save(@ModelAttribute Lotes_produccion lotes_produccion,//toma automaticamente los datos normales del formulario, crea y llena un obejto
                       @RequestParam Long id_empleado,//el formulario las envia y se reciben individualmente
                       @RequestParam Long id_producto,
                       @RequestParam Long id_materia_prima,
                       RedirectAttributes ra
    ) {

        Empleado empleado = empleadoRepository.findById(id_empleado).orElse(null);//busca las entidades, en la base de datos cuyo empleado  id fue seleccioando

        Producto producto = productoRepository.findById(id_producto).orElse(null);

        Materia_prima materiaPrima = materia_primaRepository.findById(id_materia_prima).orElse(null);

        lotes_produccion.setEmpleado(empleado);//se crean las relaciones antes estas estaban null, ahora permite seleccionar
        lotes_produccion.setProducto(producto);
        lotes_produccion.setMateria_prima(materiaPrima);

        lotes_produccionRepository.save(lotes_produccion);//hibernate guarda los lotes y las llaves foranea

        ra.addFlashAttribute("message", "Lote de producción guardado con éxito");

        return "redirect:/view/lotes_produccion";
    }


    @GetMapping("view/lotes_produccion/update/{id}")
    public String update(@PathVariable Long id, Model model) {

        Lotes_produccion lotes_produccion = lotes_produccionRepository.findById(id).orElse(null);//busca el lote existente en la base de datos

        model.addAttribute("lotes_produccion", lotes_produccion);//envia el lote al formulario, thymeleaf recibe y llena los campos existentes

        model.addAttribute("empleados", empleadoRepository.findAll());//devolvemos las tres listas ya que hay tres selects en el form

        model.addAttribute("productos", productoRepository.findAll());

        model.addAttribute("materiasPrimas", materia_primaRepository.findAll());

        return "lotes_produccion/form";
//tymeleaf necesita recibirlas para construir las opciones
    }


    @PostMapping("view/lotes_produccion/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {

        lotes_produccionRepository.deleteById(id);ra.addAttribute("message", "Lote de producción eliminado con éxito");

        return "redirect:/view/lotes_produccion";
    }
}