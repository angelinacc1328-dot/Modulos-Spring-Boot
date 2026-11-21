package com.sweetsugar.sweetsugar.mapper;

import com.sweetsugar.sweetsugar.dto.ProductoDTO;

import com.sweetsugar.sweetsugar.model.Producto;

import org.springframework.stereotype.Component;


@Component

public class ProductoMapper {

    public ProductoDTO toDTO(Producto producto) {

        ProductoDTO dto = new ProductoDTO();

        dto.setId_producto(producto.getId_producto());
        dto.setNombre(producto.getNombre());
        dto.setCategoria(producto.getCategoria());
        dto.setFecha_produccion(producto.getFecha_produccion());
        dto.setFecha_vencimiento(producto.getFecha_vencimiento());


        return dto;

    }


    public Producto toEntity(ProductoDTO dto) {

        Producto producto = new Producto();

        producto.setId_producto(dto.getId_producto());
        producto.setNombre(dto.getNombre());
        producto.setCategoria(dto.getCategoria());
        producto.setFecha_produccion(dto.getFecha_produccion());
        producto.setFecha_vencimiento(dto.getFecha_vencimiento());

        return producto;

    }

}
