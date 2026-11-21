package com.sweetsugar.sweetsugar.mapper;
import com.sweetsugar.sweetsugar.dto.ClientesDTO;
import com.sweetsugar.sweetsugar.model.Clientes;
import org.springframework.stereotype.Component;


@Component//sin este Spring no sabe todavía que puede entregárselo al Service.

//clientes entidad ---> clientes dto
public class ClientesMapper {

    public ClientesDTO toDTO(Clientes cliente){//dame un objeto clientes y yo te devuelvo un clientes dto

        ClientesDTO dto = new ClientesDTO();//creacion del dto vacio

        dto.setId_cliente(cliente.getId_cliente());
        dto.setNombre(cliente.getNombre());
        dto.setTelefono(cliente.getTelefono());//toma el nombre que esta en cliente y colocalo en el dto
        dto.setDireccion(cliente.getDireccion());
        return dto;

    }


    //Esto nos va a servir cuando hagamos un POST o PUT, porque el Controller recibirá un DTO
//desde el JSON y necesitamos convertirlo en una entidad para poder guardarla en la base de datos.


    //clientes dto --> clientes entidad

    public Clientes toEntity (ClientesDTO dto){

        Clientes cliente = new Clientes();
        cliente.setId_cliente(dto.getId_cliente());
        cliente.setNombre(dto.getNombre());//toma el nombre que esta en el dto y colocalo en la entidad clientes
        cliente.setTelefono(dto.getTelefono());
        cliente.setDireccion(dto.getDireccion());

        return cliente;
    }
}

//Clientes ──────→ ClientesDTO
//          toDTO()


//ClientesDTO ───→ Clientes
//          toEntity()
