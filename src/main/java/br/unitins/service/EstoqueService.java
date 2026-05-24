package br.unitins.service;

import br.unitins.dto.EstoqueRequestDTO;
import br.unitins.model.Estoque;
import java.util.List;

public interface EstoqueService {

    List<Estoque> findAll();

    Estoque findById(Long id);

    Estoque create(Estoque estoque);

    void update(Long id, EstoqueRequestDTO dto);

    void delete(Long id);

    
}
