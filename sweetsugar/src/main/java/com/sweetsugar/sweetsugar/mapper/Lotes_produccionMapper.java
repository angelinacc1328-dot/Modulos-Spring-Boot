
package com.sweetsugar.sweetsugar.mapper;

import com.sweetsugar.sweetsugar.dto.Lotes_produccionDTO;
import com.sweetsugar.sweetsugar.model.Lotes_produccion;
import com.sweetsugar.sweetsugar.repository.EmpleadoRepository;
import com.sweetsugar.sweetsugar.repository.ProductoRepository;
import com.sweetsugar.sweetsugar.repository.Materia_primaRepository;
import org.springframework.stereotype.Component;

@Component
public class Lotes_produccionMapper {

    private final EmpleadoRepository empleadoRepository;
    private final ProductoRepository productoRepository;
    private final Materia_primaRepository materiaPrimaRepository;

    public Lotes_produccionMapper(
            EmpleadoRepository empleadoRepository,
            ProductoRepository productoRepository,
            Materia_primaRepository materiaPrimaRepository) {

        this.empleadoRepository = empleadoRepository;
        this.productoRepository = productoRepository;
        this.materiaPrimaRepository = materiaPrimaRepository;
    }

    public Lotes_produccionDTO toDTO(Lotes_produccion lote) {

        Lotes_produccionDTO dto = new Lotes_produccionDTO();

        dto.setId_lote_produccion(lote.getId_lote_produccion());
        dto.setFecha_inicio(lote.getFecha_inicio());
        dto.setFecha_fin(lote.getFecha_fin());
        dto.setEstado(lote.getEstado());

        if (lote.getEmpleado() != null) {
            dto.setId_empleado(lote.getEmpleado().getId_empleado());
        }

        if (lote.getProducto() != null) {
            dto.setId_producto(lote.getProducto().getId_producto());
        }

        if (lote.getMateria_prima() != null) {
            dto.setId_materia_prima(
                    lote.getMateria_prima().getId_materia_prima()
            );
        }

        return dto;
    }

    public Lotes_produccion toEntity(Lotes_produccionDTO dto) {

        Lotes_produccion lote = new Lotes_produccion();

        lote.setId_lote_produccion(dto.getId_lote_produccion());
        lote.setFecha_inicio(dto.getFecha_inicio());
        lote.setFecha_fin(dto.getFecha_fin());
        lote.setEstado(dto.getEstado());

        // EMPLEADO OPCIONAL
        if (dto.getId_empleado() != null) {
            lote.setEmpleado(
                    empleadoRepository.findById(dto.getId_empleado())
                            .orElseThrow(() ->
                                    new RuntimeException("Empleado no encontrado"))
            );
        }

        // PRODUCTO OBLIGATORIO
        lote.setProducto(
                productoRepository.findById(dto.getId_producto())
                        .orElseThrow(() ->
                                new RuntimeException("Producto no encontrado"))
        );

        // MATERIA PRIMA OPCIONAL
        if (dto.getId_materia_prima() != null) {
            lote.setMateria_prima(
                    materiaPrimaRepository.findById(dto.getId_materia_prima())
                            .orElseThrow(() ->
                                    new RuntimeException("Materia prima no encontrada"))
            );
        }

        return lote;
    }
}