package br.unitins.service;

import java.util.List;

import br.unitins.dto.FornecedorRequestDTO;
import br.unitins.model.Fornecedor;

public interface FornecedorService {
    
    List<Fornecedor> findAll();

    Fornecedor findById(Long id);

    Fornecedor create(Fornecedor fornecedor);

    void update(Long id, FornecedorRequestDTO dto);

    void delete(Long id);

}
