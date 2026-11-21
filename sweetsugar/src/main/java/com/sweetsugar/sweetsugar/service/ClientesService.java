package com.sweetsugar.sweetsugar.service;

import com.sweetsugar.sweetsugar.dto.ClientesDTO;
import com.sweetsugar.sweetsugar.mapper.ClientesMapper;
import com.sweetsugar.sweetsugar.model.Clientes;
import com.sweetsugar.sweetsugar.repository.ClientesRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service//Esta clase contiene lógica de negocio y quiero que Spring la administre."
public class ClientesService {

        private final ClientesRepository clientesRepository;
        private final ClientesMapper clientesMapper;

    public ClientesService(ClientesRepository clientesRepository,
                           ClientesMapper clientesMapper) {
        this.clientesRepository = clientesRepository;
        this.clientesMapper = clientesMapper;
    }


    public List<ClientesDTO> obtenerTodos(){
        List<Clientes> clientes = clientesRepository.findAll();//obtenemos todas las entidades
        List<ClientesDTO> resultado = new ArrayList<>();//lista que devuelve dto

        for(Clientes cliente : clientes){//el for convierte cada clientes en un  clientedto usando el mapper
            resultado.add(clientesMapper.toDTO(cliente));
        }//"Convierte este cliente de Entity a DTO y agrégalo a la lista resultado."
        return resultado;
    }


    public ClientesDTO obtenerPorId(Long id){
        Clientes cliente = clientesRepository.findById(id).orElseThrow(() -> new RuntimeException("cliente no encontrado"));
//busca id cliente
        return clientesMapper.toDTO(cliente);//lo convierte en dto
    }

    public ClientesDTO guardar(ClientesDTO dto){

        Clientes cliente =  clientesMapper.toEntity(dto);
        clientesRepository.save(cliente);
        return clientesMapper.toDTO(cliente);
    }

    public ClientesDTO actualizar(Long id, ClientesDTO dto){
        //buscamos si el cliente existe en la base datos
       Clientes clienteExistente = clientesRepository.findById(id).orElseThrow(() -> new RuntimeException("cliente no encontrado con id :" + id));

       //actualizamos los datos de la entidad con los que vienen en el  dto
       clienteExistente.setNombre(dto.getNombre());
       clienteExistente.setTelefono(dto.getTelefono());
       clienteExistente.setDireccion(dto.getDireccion());

       //guardamos los cambios y devolvemos el dto actualizado

        Clientes clienteGuardado = clientesRepository.save(clienteExistente);
        return clientesMapper.toDTO(clienteGuardado);
    }

    public void eliminar (Long id){
        if(!clientesRepository.existsById(id)){
            throw new RuntimeException("cliente no encontrado con id:" + id);
        }
        clientesRepository.deleteById(id);
    }
    }

//se inicializan los atributos a travez del constructor
// accion del constructor "Ah, ClientesService necesita un ClientesRepository y un ClientesMapper. Yo se los voy a proporcionar."
//
//Eso se llama inyección de dependencias.