package com.sweetsugar.sweetsugar.service;
import com.sweetsugar.sweetsugar.dto.ProvedorDTO;
import com.sweetsugar.sweetsugar.mapper.ProvedorMapper;
import com.sweetsugar.sweetsugar.model.Provedor;
import com.sweetsugar.sweetsugar.repository.ProvedorRepository;
import org.springframework.stereotype.Service;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


import java.util.ArrayList;
import java.util.List;

@Service

public class ProvedorService {
    private final ProvedorRepository provedorRepository;
    private final ProvedorMapper provedorMapper;


    public ProvedorService(ProvedorRepository provedorRepository, ProvedorMapper
            provedorMapper) {
        this.provedorRepository = provedorRepository;
        this.provedorMapper = provedorMapper;
    }


    public List<ProvedorDTO> obtenerTodos() {
        List<Provedor> provedores = provedorRepository.findAll();
        List<ProvedorDTO> resultado = new ArrayList<>();

        for (Provedor provedor : provedores) {
            resultado.add(provedorMapper.toDTO(provedor));
        }
        return resultado;
    }


    public ProvedorDTO obtenerPorId(Long id) {
        Provedor provedor = provedorRepository.findById(id).orElseThrow(() -> new RuntimeException("provedor no encontrado"));
        return provedorMapper.toDTO(provedor);
    }


    public ProvedorDTO guardar(ProvedorDTO dto) {
        Provedor provedor = provedorMapper.toEntity(dto);
        provedorRepository.save(provedor);
        return provedorMapper.toDTO(provedor);

    }

    public ProvedorDTO actualizar(Long id, ProvedorDTO dto) {
        Provedor provedorExistente = provedorRepository.findById(id).orElseThrow(() -> new RuntimeException("provedor no encontrado con id:" + id));
        provedorExistente.setNombre(dto.getNombre());
        provedorExistente.setContacto(dto.getContacto());
        provedorExistente.setCertificaciones(dto.getCertificaciones());


        Provedor provedorGuardado = provedorRepository.save(provedorExistente);
        return provedorMapper.toDTO(provedorGuardado);
    }

    public void eliminar(Long id) {
        if (!provedorRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Proveedor no encontrado con id: " + id
            );
        }

        try {
            provedorRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "No se puede eliminar el proveedor porque tiene materias primas asociadas."
            );
        }
    }
}