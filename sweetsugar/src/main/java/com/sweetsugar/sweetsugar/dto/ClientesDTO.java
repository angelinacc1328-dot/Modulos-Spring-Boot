package com.sweetsugar.sweetsugar.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ClientesDTO {
    private Long id_cliente;
    private String nombre;
    private String telefono;
    private String direccion;
}
//el dto no es una entidad en la base de datos
//es un objeto que transporta info
//ESTO REPRESENTA LA INFO QUE QUEREMOS RECIBIR Y ENVIAR por medio de nuestra api
//no siempre queremos exponer nuestros datos
//con el dto nos permite decicir que datos salen y entran de nuestra api