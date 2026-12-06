
package com.sweetsugar.sweetsugar.service;

import com.sweetsugar.sweetsugar.dto.ProductoDTO;
import com.sweetsugar.sweetsugar.mapper.ProductoMapper;
import com.sweetsugar.sweetsugar.model.Producto;
import com.sweetsugar.sweetsugar.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private ProductoMapper productoMapper;

    @InjectMocks
    private ProductoService productoService;

    @Test
    void obtenerTodos() {
        Producto producto = new Producto();
        ProductoDTO dto = new ProductoDTO();

        when(productoRepository.findAll()).thenReturn(List.of(producto));
        when(productoMapper.toDTO(producto)).thenReturn(dto);

        List<ProductoDTO> resultado = productoService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals(dto, resultado.get(0));
        verify(productoRepository).findAll();
        verify(productoMapper).toDTO(producto);
    }

    @Test
    void obtenerPorId() {
        Producto producto = new Producto();
        ProductoDTO dto = new ProductoDTO();

        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));
        when(productoMapper.toDTO(producto)).thenReturn(dto);

        ProductoDTO resultado = productoService.obtenerPorId(1L);

        assertEquals(dto, resultado);
    }

    @Test
    void obtenerPorIdNoExistente() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> productoService.obtenerPorId(99L));
    }

    @Test
    void guardar() {
        ProductoDTO dto = new ProductoDTO();
        Producto producto = new Producto();
        Producto productoGuardado = new Producto();

        when(productoMapper.toEntity(dto)).thenReturn(producto);
        when(productoRepository.save(producto)).thenReturn(productoGuardado);
        when(productoMapper.toDTO(productoGuardado)).thenReturn(dto);

        ProductoDTO resultado = productoService.guardar(dto);

        assertEquals(dto, resultado);
        verify(productoRepository).save(producto);
    }

    @Test
    void actualizar() {
        Producto producto = new Producto();
        ProductoDTO dto = new ProductoDTO();

        dto.setNombre("Gomitas");
        dto.setCategoria("Dulces");

        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));
        when(productoRepository.save(producto)).thenReturn(producto);
        when(productoMapper.toDTO(producto)).thenReturn(dto);

        ProductoDTO resultado = productoService.actualizar(1L, dto);

        assertEquals("Gomitas", producto.getNombre());
        assertEquals("Dulces", producto.getCategoria());
        assertEquals(dto, resultado);
    }

    @Test
    void actualizarNoExistente() {
        ProductoDTO dto = new ProductoDTO();

        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> productoService.actualizar(99L, dto));
    }

    @Test
    void eliminar() {
        when(productoRepository.existsById(1L)).thenReturn(true);

        productoService.eliminar(1L);

        verify(productoRepository).deleteById(1L);
    }

    @Test
    void eliminarNoExistente() {
        when(productoRepository.existsById(99L)).thenReturn(false);

        assertThrows(RuntimeException.class,
                () -> productoService.eliminar(99L));

        verify(productoRepository, never()).deleteById(99L);
    }
}
