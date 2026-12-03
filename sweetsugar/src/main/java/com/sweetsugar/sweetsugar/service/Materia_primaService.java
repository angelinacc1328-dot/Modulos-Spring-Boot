package com.sweetsugar.sweetsugar.service;
import com.sweetsugar.sweetsugar.dto.Materia_primaDTO;
import com.sweetsugar.sweetsugar.model.Materia_prima;
import com.sweetsugar.sweetsugar.mapper.Materia_primaMapper;
import com.sweetsugar.sweetsugar.repository.Materia_primaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service

public class Materia_primaService {
    private final Materia_primaRepository materia_primaRepository;
    private final Materia_primaMapper materia_primaMapper;

    public Materia_primaService(Materia_primaRepository materia_primaRepository,
                                Materia_primaMapper materia_primaMapper) {
        this.materia_primaRepository = materia_primaRepository;
        this.materia_primaMapper = materia_primaMapper;

    }
        public List<Materia_primaDTO> obtenerTodos () {
            List<Materia_prima> materias_primas = materia_primaRepository.findAll();
            List<Materia_primaDTO> resultado = new ArrayList<>();

            for (Materia_prima materia_prima : materias_primas) {
                resultado.add(materia_primaMapper.toDTO(materia_prima));
            }

            return resultado;
        }


        public Materia_primaDTO obtenerPorId (Long id)
        {
            Materia_prima materia_prima = materia_primaRepository.findById(id).orElseThrow(() -> new RuntimeException("materia prima no encontrada"));
            return materia_primaMapper.toDTO(materia_prima);
        }

    public Materia_primaDTO guardar(Materia_primaDTO dto) {
        Materia_prima materia_prima = materia_primaMapper.toEntity(dto);

        Materia_prima materiaGuardada = materia_primaRepository.save(materia_prima);

        return materia_primaMapper.toDTO(materiaGuardada);
    }
    public Materia_primaDTO actualizar(Long id, Materia_primaDTO dto) {

        Materia_prima materiaExistente = materia_primaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Materia prima no encontrada con id: " + id
                ));

        materiaExistente.setNombre(dto.getNombre());
        materiaExistente.setFecha_recepcion(dto.getFecha_recepcion());
        materiaExistente.setEstado_aprobacion(dto.getEstado_aprobacion());

        // Actualizar el proveedor asociado
        Materia_prima materiaActualizada = materia_primaMapper.toEntity(dto);
        materiaExistente.setProvedor(materiaActualizada.getProvedor());

        Materia_prima materia_primaGuardada =
                materia_primaRepository.save(materiaExistente);

        return materia_primaMapper.toDTO(materia_primaGuardada);
    }

        public void eliminar (Long id)
        {
            if (!materia_primaRepository.existsById(id)) {
                throw new RuntimeException("materia no encontrada con id:" + id);
            }
            materia_primaRepository.deleteById(id);
        }

    }



