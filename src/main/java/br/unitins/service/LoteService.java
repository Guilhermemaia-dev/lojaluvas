package br.unitins.service;

import java.util.List;

import br.unitins.dto.LoteRequestDTO;
import br.unitins.model.Lote;

public interface LoteService {

    List<Lote> findAll();

    Lote findById(Long id);

    Lote create(Lote lote);

    void update(Long id, LoteRequestDTO dto);

    void delete(Long id);
    
}
