
package com.sweetsugar.sweetsugar.mapper;

import com.sweetsugar.sweetsugar.dto.ClientesDTO;
import com.sweetsugar.sweetsugar.model.Clientes;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClientesMapperTest {

    private final ClientesMapper mapper = new ClientesMapper();

    @Test
    void convertirClienteADTO() {

        Clientes cliente = new Clientes();
        cliente.setId_cliente(1L);
        cliente.setNombre("Perla");
        cliente.setTelefono("3001234567");
        cliente.setDireccion("Soacha");

        ClientesDTO dto = mapper.toDTO(cliente);

        assertEquals(1L, dto.getId_cliente());
        assertEquals("Perla", dto.getNombre());
        assertEquals("3001234567", dto.getTelefono());
        assertEquals("Soacha", dto.getDireccion());
    }

    @Test
    void convertirDTOACliente() {

        ClientesDTO dto = new ClientesDTO();
        dto.setId_cliente(2L);
        dto.setNombre("Angel");
        dto.setTelefono("3109876543");
        dto.setDireccion("Bogotá");

        Clientes cliente = mapper.toEntity(dto);

        assertEquals(2L, cliente.getId_cliente());
        assertEquals("Angel", cliente.getNombre());
        assertEquals("3109876543", cliente.getTelefono());
        assertEquals("Bogotá", cliente.getDireccion());
    }
}
