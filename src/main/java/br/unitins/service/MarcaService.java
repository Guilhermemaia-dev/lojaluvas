package br.unitins.service;

import java.util.List;

import br.unitins.dto.MarcaRequestDTO;
import br.unitins.model.Marca;

public interface MarcaService {

    List<Marca> findAll();

    Marca findById(Long id);

    List<Marca> findByNome(String nome);

    Marca create(MarcaRequestDTO marca);

    void update(Long id, MarcaRequestDTO marca);

    void delete(Long id);
}