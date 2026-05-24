package br.unitins.service;

import java.util.List;

import br.unitins.dto.LuvaRequestDTO;
import br.unitins.model.Luva;

public interface LuvaService {
    List<Luva> findAll();

    Luva findById(Long id);

    List<Luva> findByMarca(String marca);

    List<Luva> findByTamanho(String tamanho);

    List<Luva> findByModalidade(String modalidade);

    List<Luva> findByCorLuva(String corLuva);

    Luva create(LuvaRequestDTO luva);
    
    void update(Long id, LuvaRequestDTO luva);

    void delete(Long id);
}
