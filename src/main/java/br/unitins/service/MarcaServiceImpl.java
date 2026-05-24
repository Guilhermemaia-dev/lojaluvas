package br.unitins.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import br.unitins.dto.MarcaRequestDTO;
import br.unitins.model.Marca;
import br.unitins.repository.MarcaRepository;

@ApplicationScoped
public class MarcaServiceImpl implements MarcaService {

    @Inject
    MarcaRepository repository;

    @Override
    public List<Marca> findAll() {
        return repository.listAll();
    }

    @Override
    public Marca findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Marca> findByNome(String nome) {
        return repository.find("nome like ?1", "%" + nome + "%").list();
    }

    @Override
    @Transactional
    public Marca create(MarcaRequestDTO dto) {
        Marca marca = new Marca();
        marca.setNome(dto.nome());
        repository.persist(marca);
        return marca;
    }

    @Override
    @Transactional
    public void update(Long id, MarcaRequestDTO dto) {
        Marca marca = repository.findById(id);

        if (marca == null) {
            throw new RuntimeException("Marca não encontrada");
        }

        marca.setNome(dto.nome());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        boolean removido = repository.deleteById(id);

        if (!removido) {
            throw new RuntimeException("Marca não encontrada");
        }
    }
}