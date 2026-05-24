package br.unitins.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import br.unitins.dto.FornecedorRequestDTO;
import br.unitins.model.Fornecedor;
import br.unitins.repository.FornecedorRepository;

@ApplicationScoped
public class FornecedorServiceImpl implements FornecedorService {

    @Inject
    FornecedorRepository repository;

    @Override
    public List<Fornecedor> findAll() {
        return repository.listAll();
    }

    @Override
    public Fornecedor findById(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public Fornecedor create(Fornecedor fornecedor) {
        repository.persist(fornecedor);
        return fornecedor;
    }

    @Override
    @Transactional
    public void update(Long id, FornecedorRequestDTO dto) {

        Fornecedor fornecedor = repository.findById(id);

        if (fornecedor == null) {
            throw new RuntimeException("Fornecedor não encontrado");
        }

        fornecedor.setNome(dto.nome());
        fornecedor.setTelefone(dto.telefone());
    }

    @Override
    @Transactional
    public void delete(Long id) {

        boolean removido = repository.deleteById(id);

        if (!removido) {
            throw new RuntimeException("Fornecedor não encontrado");
        }
    }
}