package com.sweetsugar.sweetsugar.controller;
import com.sweetsugar.sweetsugar.dto.ClientesDTO;
import com.sweetsugar.sweetsugar.service.ClientesService;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // indica que la clase recibe peticiones http y devuelve datos en formato tipo json
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://sweetsugar-front-end.vercel.app",
        "https://sweetsugar-front-end-git-main-angelina-28a2.vercel.app"
})
@RequestMapping("/api/clientes")
//get mapping indica la ruta url en la que se ejecutara el metodo cuando haya una peticion get clientes


    public class ClientesController {
    //@Autowired //este le dice a spring que le entrege un objeto de esta clase automaticamente , ya no lo hacemos manualmente
    private final  ClientesService clientesService;

public ClientesController(ClientesService clientesService){
    this.clientesService = clientesService;
}

    @GetMapping
    public List<ClientesDTO> getAll()
    {
        return clientesService.obtenerTodos();// aqui la api trae informacion de los clientes registrados
    }


    @GetMapping("/{id}")
    public ClientesDTO getById (@PathVariable Long id)//obtiene un valor que viene dentro de la url
    {
        return clientesService.obtenerPorId(id);//trae info de un usuario en especifico
    }


    @PostMapping
    public ClientesDTO create (@RequestBody ClientesDTO dto)
    {
        return clientesService.guardar(dto);
    }

    @PutMapping("/{id}")
    public ClientesDTO update (@PathVariable Long id, @RequestBody ClientesDTO dto)
    {
        return clientesService.actualizar(id, dto);//el path v indica el recurso al que le vamos a hacer el cambio
    }//y el request body contiene los nuevos datos que se le asignaran al a ese cliente en el cuerpo json

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        clientesService.eliminar(id);
    }
}
