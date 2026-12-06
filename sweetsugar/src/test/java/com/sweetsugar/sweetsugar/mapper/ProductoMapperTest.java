
package com.sweetsugar.sweetsugar.mapper;

import com.sweetsugar.sweetsugar.dto.ProductoDTO;
import com.sweetsugar.sweetsugar.model.Producto;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ProductoMapperTest {

    private final ProductoMapper mapper = new ProductoMapper();

    @Test
    void convertirProductoADTO() {

        Producto producto = new Producto();
        producto.setId_producto(1L);
        producto.setNombre("Gomitas de fresa");
        producto.setCategoria("Dulces");
        producto.setFecha_produccion(LocalDate.of(2026, 12, 1));
        producto.setFecha_vencimiento(LocalDate.of(2027, 6, 1));

        ProductoDTO dto = mapper.toDTO(producto);

        assertEquals(1L, dto.getId_producto());
        assertEquals("Gomitas de fresa", dto.getNombre());
        assertEquals("Dulces", dto.getCategoria());
        assertEquals(LocalDate.of(2026, 12, 1), dto.getFecha_produccion());
        assertEquals(LocalDate.of(2027, 6, 1), dto.getFecha_vencimiento());
    }

    @Test
    void convertirDTOAProducto() {

        ProductoDTO dto = new ProductoDTO();
        dto.setId_producto(2L);
        dto.setNombre("Caramelos de limón");
        dto.setCategoria("Caramelos");
        dto.setFecha_produccion(LocalDate.of(2026, 11, 15));
        dto.setFecha_vencimiento(LocalDate.of(2027, 5, 15));

        Producto producto = mapper.toEntity(dto);

        assertEquals(2L, producto.getId_producto());
        assertEquals("Caramelos de limón", producto.getNombre());
        assertEquals("Caramelos", producto.getCategoria());
        assertEquals(LocalDate.of(2026, 11, 15), producto.getFecha_produccion());
        assertEquals(LocalDate.of(2027, 5, 15), producto.getFecha_vencimiento());
    }
}
