package com.sweetsugar.sweetsugar.service;
import com.sweetsugar.sweetsugar.dto.Lotes_produccionDTO;
import com.sweetsugar.sweetsugar.model.Lotes_produccion;
import com.sweetsugar.sweetsugar.mapper.Lotes_produccionMapper;
import com.sweetsugar.sweetsugar.repository.Lotes_produccionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service

public class Lotes_produccionService {
    private final Lotes_produccionRepository lotes_ProduccionRepository;
    private final Lotes_produccionMapper lotes_ProduccionMapper;

    public Lotes_produccionService(Lotes_produccionRepository lotes_ProduccionRepository,
                                   Lotes_produccionMapper lotes_ProduccionMapper) {
        this.lotes_ProduccionRepository = lotes_ProduccionRepository;
        this.lotes_ProduccionMapper = lotes_ProduccionMapper;
    }

    public List<Lotes_produccionDTO> obtenerTodos() {
        List<Lotes_produccion> lotes_produccion = lotes_ProduccionRepository.findAll();
        List<Lotes_produccionDTO> resultado = new ArrayList<>();

        for (Lotes_produccion lote_produccion : lotes_produccion) {
            resultado.add(lotes_ProduccionMapper.toDTO(lote_produccion));
        }
        return resultado;
    }

    public Lotes_produccionDTO obtenerPorId(Long id) {
        Lotes_produccion lote_produccion = lotes_ProduccionRepository.findById(id).orElseThrow(() -> new RuntimeException("lote de produccion no encontrado"));
        return lotes_ProduccionMapper.toDTO(lote_produccion);
    }

    public Lotes_produccionDTO guardar(Lotes_produccionDTO dto) {
        Lotes_produccion lote_produccion = lotes_ProduccionMapper.toEntity(dto);
        lotes_ProduccionRepository.save(lote_produccion);
        return lotes_ProduccionMapper.toDTO(lote_produccion);
    }

    public Lotes_produccionDTO actualizar(Long id, Lotes_produccionDTO dto) {
        Lotes_produccion lote_produccionExistente = lotes_ProduccionRepository.findById(id).orElseThrow(() -> new RuntimeException("lote de produccion no encontrado con id:" + id));
        lote_produccionExistente.setFecha_inicio(dto.getFecha_inicio());
        lote_produccionExistente.setFecha_fin(dto.getFecha_fin());
        lote_produccionExistente.setEstado(dto.getEstado());

        Lotes_produccion lotes_produccionGuardado = lotes_ProduccionRepository.save(lote_produccionExistente);
        return lotes_ProduccionMapper.toDTO(lotes_produccionGuardado);

    }
    public void eliminar (Long id)
    {
        if(!lotes_ProduccionRepository.existsById(id))
        {
            throw new RuntimeException("lote de produccion no encontrado con id:" + id);
        }
        lotes_ProduccionRepository.deleteById(id);
    }
}

