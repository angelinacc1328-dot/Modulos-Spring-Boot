
package com.sweetsugar.sweetsugar.mapper;

import com.sweetsugar.sweetsugar.dto.Materia_primaDTO;
import com.sweetsugar.sweetsugar.model.Materia_prima;
import com.sweetsugar.sweetsugar.repository.ProvedorRepository;
import org.springframework.stereotype.Component;

@Component
public class Materia_primaMapper {

    private final ProvedorRepository provedorRepository;

    public Materia_primaMapper(ProvedorRepository provedorRepository) {
        this.provedorRepository = provedorRepository;
    }

    public Materia_primaDTO toDTO(Materia_prima materia_prima) {
        Materia_primaDTO dto = new Materia_primaDTO();

        dto.setId_materia_prima(materia_prima.getId_materia_prima());
        dto.setNombre(materia_prima.getNombre());
        dto.setEstado_aprobacion(materia_prima.getEstado_aprobacion());
        dto.setFecha_recepcion(materia_prima.getFecha_recepcion());

        if (materia_prima.getProvedor() != null) {
            dto.setId_provedor(
                    materia_prima.getProvedor().getId_provedor()
            );
        }

        return dto;
    }

    public Materia_prima toEntity(Materia_primaDTO dto) {
        Materia_prima materia_prima = new Materia_prima();

        materia_prima.setId_materia_prima(dto.getId_materia_prima());
        materia_prima.setNombre(dto.getNombre());
        materia_prima.setEstado_aprobacion(dto.getEstado_aprobacion());
        materia_prima.setFecha_recepcion(dto.getFecha_recepcion());

        if (dto.getId_provedor() != null) {
            materia_prima.setProvedor(
                    provedorRepository.findById(dto.getId_provedor())
                            .orElseThrow(() ->
                                    new RuntimeException("Proveedor no encontrado")
                            )
            );
        }

        return materia_prima;
    }
}
