
package com.sweetsugar.sweetsugar.mapper;

import com.sweetsugar.sweetsugar.dto.Lotes_produccionDTO;
import com.sweetsugar.sweetsugar.model.Lotes_produccion;
import com.sweetsugar.sweetsugar.model.Empleado;
import com.sweetsugar.sweetsugar.model.Producto;
import com.sweetsugar.sweetsugar.model.Materia_prima;
import com.sweetsugar.sweetsugar.repository.EmpleadoRepository;
import com.sweetsugar.sweetsugar.repository.ProductoRepository;
import com.sweetsugar.sweetsugar.repository.Materia_primaRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class Lotes_produccionMapperTest {

    @Mock
    private EmpleadoRepository empleadoRepository;

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private Materia_primaRepository materiaPrimaRepository;

    @InjectMocks
    private Lotes_produccionMapper mapper;

    @Test
    void convertirLoteADTO() {
        Lotes_produccion lote = new Lotes_produccion();
        Empleado empleado = new Empleado();
        Producto producto = new Producto();
        Materia_prima materia = new Materia_prima();

        empleado.setId_empleado(1L);
        producto.setId_producto(2L);
        materia.setId_materia_prima(3L);

        lote.setId_lote_produccion(4L);
        lote.setFecha_inicio(LocalDate.of(2026, 1, 10));
        lote.setFecha_fin(LocalDate.of(2026, 1, 12));
        lote.setEstado("Finalizado");
        lote.setEmpleado(empleado);
        lote.setProducto(producto);
        lote.setMateria_prima(materia);

        Lotes_produccionDTO dto = mapper.toDTO(lote);

        assertEquals(4L, dto.getId_lote_produccion());
        assertEquals(LocalDate.of(2026, 1, 10), dto.getFecha_inicio());
        assertEquals(LocalDate.of(2026, 1, 12), dto.getFecha_fin());
        assertEquals("Finalizado", dto.getEstado());
        assertEquals(1L, dto.getId_empleado());
        assertEquals(2L, dto.getId_producto());
        assertEquals(3L, dto.getId_materia_prima());
    }

    @Test
    void convertirLoteADTOsinRelacionesOpcionales() {
        Lotes_produccion lote = new Lotes_produccion();
        Producto producto = new Producto();

        producto.setId_producto(2L);

        lote.setProducto(producto);

        Lotes_produccionDTO dto = mapper.toDTO(lote);

        assertNull(dto.getId_empleado());
        assertNull(dto.getId_materia_prima());
        assertEquals(2L, dto.getId_producto());
    }

    @Test
    void convertirDTOALote() {
        Lotes_produccionDTO dto = new Lotes_produccionDTO();
        Empleado empleado = new Empleado();
        Producto producto = new Producto();
        Materia_prima materia = new Materia_prima();

        empleado.setId_empleado(1L);
        producto.setId_producto(2L);
        materia.setId_materia_prima(3L);

        dto.setId_lote_produccion(4L);
        dto.setFecha_inicio(LocalDate.of(2026, 1, 10));
        dto.setFecha_fin(LocalDate.of(2026, 1, 12));
        dto.setEstado("Finalizado");
        dto.setId_empleado(1L);
        dto.setId_producto(2L);
        dto.setId_materia_prima(3L);

        when(empleadoRepository.findById(1L)).thenReturn(Optional.of(empleado));
        when(productoRepository.findById(2L)).thenReturn(Optional.of(producto));
        when(materiaPrimaRepository.findById(3L)).thenReturn(Optional.of(materia));

        Lotes_produccion lote = mapper.toEntity(dto);

        assertEquals(4L, lote.getId_lote_produccion());
        assertEquals("Finalizado", lote.getEstado());
        assertEquals(empleado, lote.getEmpleado());
        assertEquals(producto, lote.getProducto());
        assertEquals(materia, lote.getMateria_prima());
    }

    @Test
    void convertirDTOALoteSinRelacionesOpcionales() {
        Lotes_produccionDTO dto = new Lotes_produccionDTO();
        Producto producto = new Producto();

        dto.setId_producto(2L);
        producto.setId_producto(2L);

        when(productoRepository.findById(2L)).thenReturn(Optional.of(producto));

        Lotes_produccion lote = mapper.toEntity(dto);

        assertNull(lote.getEmpleado());
        assertNull(lote.getMateria_prima());
        assertEquals(producto, lote.getProducto());
    }

    @Test
    void convertirDTOALoteConEmpleadoInexistente() {
        Lotes_produccionDTO dto = new Lotes_produccionDTO();
        dto.setId_empleado(1L);

        when(empleadoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> mapper.toEntity(dto));
    }

    @Test
    void convertirDTOALoteConProductoInexistente() {
        Lotes_produccionDTO dto = new Lotes_produccionDTO();
        dto.setId_producto(2L);

        when(productoRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> mapper.toEntity(dto));
    }
}

