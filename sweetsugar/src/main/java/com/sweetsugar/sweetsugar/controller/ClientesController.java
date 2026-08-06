package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.model.Clientes;
import com.sweetsugar.sweetsugar.repository.ClientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // indica que la clase recibe peticiones http y devuelve datos en formato tipo json
@RequestMapping("/api/clientes")
//get mapping indica la ruta url en la que se ejecutara el metodo cuando haya una peticion get clientes


    public class ClientesController {
    @Autowired //este le dice a spring que le entrege un objeto de esta clase automaticamente , ya no lo hacemos manualmente
    private ClientesRepository clientesRepository;



    @GetMapping
    public List<Clientes> getAll()
    {
        return clientesRepository.findAll();// aqui la api trae informacion de los clientes registrados
    }


    @GetMapping("/{id}")
    public Clientes getById (@PathVariable Long id)//obtiene un valor que viene dentro de la url
    {
        return clientesRepository.findById(id).orElse(null);//trae info de un usuario en especifico
    }


    @PostMapping
    public Clientes create (@RequestBody Clientes clientes)
    {
        return clientesRepository.save(clientes);
    }

    @PutMapping("/{id}")
    public Clientes update (@PathVariable Long id, @RequestBody Clientes clientes)
    {
        clientes.setId_cliente(id);
        return clientesRepository.save(clientes);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        clientesRepository.deleteById(id);
    }
}
