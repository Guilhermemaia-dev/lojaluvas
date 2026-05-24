package br.unitins.service;
import java.util.List;

import br.unitins.dto.MaterialRequestDTO;
import br.unitins.model.Material;
import br.unitins.repository.MaterialRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class MaterialServiceImpl implements MaterialService {

    @Inject
    MaterialRepository repository;

    @Override
    public List<Material> findAll() {
        return repository.listAll();
    }

    @Override
    public Material findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Material> findByNome(String nome) {
        return repository.find("nome like ?1","%" + nome + "%").list();
    }

    @Override
    public Material create(Material material) {
        repository.persist(material);
        return material;
    }

    @Override 
    @Transactional
    public void update(Long id, MaterialRequestDTO dto) {
        Material material = repository.findById(id);

        if(material == null) {
            throw new RuntimeException("Material não encontrado");
        }

        material.setNome(dto.nome());
    
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Material material = repository.findById(id);

        if(material == null) {
            throw new RuntimeException("Material não encontrado");
        }

        repository.delete(material);
    }
    
    
}
