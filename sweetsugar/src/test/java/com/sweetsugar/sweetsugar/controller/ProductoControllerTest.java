
package com.sweetsugar.sweetsugar.controller;

import com.sweetsugar.sweetsugar.dto.ProductoDTO;
import com.sweetsugar.sweetsugar.service.ProductoService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoControllerTest {

    @Mock
    private ProductoService productoService;

    @InjectMocks
    private ProductoController productoController;

    @Test
    void obtenerTodosLosProductos() {
        ProductoDTO producto = new ProductoDTO();
        producto.setId_producto(1L);
        producto.setNombre("Gomitas");
        producto.setCategoria("Dulces");
        producto.setFecha_produccion(LocalDate.of(2026, 1, 10));
        producto.setFecha_vencimiento(LocalDate.of(2026, 12, 10));

        when(productoService.obtenerTodos()).thenReturn(List.of(producto));

        List<ProductoDTO> resultado = productoController.getALL();

        assertEquals(1, resultado.size());
        assertEquals("Gomitas", resultado.get(0).getNombre());

        verify(productoService).obtenerTodos();
    }

    @Test
    void obtenerProductoPorId() {
        ProductoDTO producto = new ProductoDTO();
        producto.setId_producto(1L);
        producto.setNombre("Gomitas");

        when(productoService.obtenerPorId(1L)).thenReturn(producto);

        ProductoDTO resultado = productoController.getById(1L);

        assertEquals(1L, resultado.getId_producto());
        assertEquals("Gomitas", resultado.getNombre());

        verify(productoService).obtenerPorId(1L);
    }

    @Test
    void crearProducto() {
        ProductoDTO dto = new ProductoDTO();
        dto.setNombre("Gomitas");
        dto.setCategoria("Dulces");
        dto.setFecha_produccion(LocalDate.of(2026, 1, 10));
        dto.setFecha_vencimiento(LocalDate.of(2026, 12, 10));

        ProductoDTO guardado = new ProductoDTO();
        guardado.setId_producto(1L);
        guardado.setNombre("Gomitas");
        guardado.setCategoria("Dulces");
        guardado.setFecha_produccion(LocalDate.of(2026, 1, 10));
        guardado.setFecha_vencimiento(LocalDate.of(2026, 12, 10));

        when(productoService.guardar(dto)).thenReturn(guardado);

        ProductoDTO resultado = productoController.create(dto);

        assertEquals(1L, resultado.getId_producto());
        assertEquals("Gomitas", resultado.getNombre());

        verify(productoService).guardar(dto);
    }

    @Test
    void actualizarProducto() {
        ProductoDTO dto = new ProductoDTO();
        dto.setNombre("Gomitas actualizadas");
        dto.setCategoria("Caramelos");
        dto.setFecha_produccion(LocalDate.of(2026, 2, 10));
        dto.setFecha_vencimiento(LocalDate.of(2026, 11, 10));

        when(productoService.actualizar(1L, dto)).thenReturn(dto);

        ProductoDTO resultado = productoController.update(1L, dto);

        assertEquals("Gomitas actualizadas", resultado.getNombre());
        assertEquals("Caramelos", resultado.getCategoria());

        verify(productoService).actualizar(1L, dto);
    }

    @Test
    void eliminarProducto() {
        doNothing().when(productoService).eliminar(1L);

        assertDoesNotThrow(() -> productoController.delete(1L));

        verify(productoService).eliminar(1L);
    }
}

