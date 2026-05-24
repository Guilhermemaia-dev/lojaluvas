package br.unitins.service;
import java.util.List;

import br.unitins.dto.MaterialRequestDTO;
import br.unitins.model.Material;

public interface MaterialService {

    List<Material> findAll();

    Material findById(Long id);
    
    List<Material> findByNome(String nome);

    Material create(Material material);

    void update(Long id, MaterialRequestDTO dto);

    void delete(Long id);


    
}
