package com.sweetsugar.sweetsugar.service;
import com.sweetsugar.sweetsugar.dto.ProductoDTO;
import com.sweetsugar.sweetsugar.model.Producto;
import com.sweetsugar.sweetsugar.mapper.ProductoMapper;
import com.sweetsugar.sweetsugar.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service

public class ProductoService {
    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;

    public ProductoService(ProductoRepository productoRepository,
                           ProductoMapper productoMapper) {
        this.productoRepository = productoRepository;
        this.productoMapper = productoMapper;
    }


    public List<ProductoDTO> obtenerTodos() {
        List<Producto> productos = productoRepository.findAll();
        List<ProductoDTO> resultado = new ArrayList<>();

        for (Producto producto : productos) {
            resultado.add(productoMapper.toDTO(producto));
        }
        return resultado;
    }


    public ProductoDTO obtenerPorId(Long id)
    {
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("producto no encontrado"));
        return productoMapper.toDTO(producto);
    }


    public ProductoDTO guardar(ProductoDTO dto)
    {
        Producto producto = productoMapper.toEntity(dto);
        productoRepository.save(producto);
        return productoMapper.toDTO(producto);
    }

    public ProductoDTO actualizar(Long id, ProductoDTO dto)
    {
        Producto productoExistente = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("producto no encontrado con id :" + id));
        productoExistente.setNombre(dto.getNombre());
        productoExistente.setCategoria(dto.getCategoria());
        productoExistente.setFecha_produccion(dto.getFecha_produccion());
        productoExistente.setFecha_vencimiento(dto.getFecha_vencimiento());

        Producto productoGuardado = productoRepository.save(productoExistente);
        return productoMapper.toDTO(productoGuardado);
    }

    public void eliminar(Long id)
    {
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("producto no encontrado con id:" + id);
        }
        productoRepository.deleteById(id);
    }
}