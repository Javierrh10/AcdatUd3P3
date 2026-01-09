package com.javierrh10.empresa_api.service;

import com.javierrh10.empresa_api.entity.Empresa;
import com.javierrh10.empresa_api.repository.EmpresaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Esta clase ...
 *
 * @Autor: Javier Raposo Huelva
 * @Version: 2026:01
 */
@Service
public class EmpresaService {

    private final EmpresaRepository empresaRepository;

    public EmpresaService(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    public List<Empresa> listar() {
        return empresaRepository.findAll();
    }

    public Empresa crear(Empresa empresa) {
        return empresaRepository.save(empresa);
    }
}