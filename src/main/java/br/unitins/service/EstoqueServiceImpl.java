package br.unitins.service;

import java.util.List;

import br.unitins.dto.EstoqueRequestDTO;
import br.unitins.model.Estoque;
import br.unitins.model.Item;
import br.unitins.repository.EstoqueRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EstoqueServiceImpl implements EstoqueService {

    @Inject
    EstoqueRepository repository;

    @Override
    public List<Estoque> findAll() {
        return repository.listAll();
    }

    @Override
    public Estoque findById(Long id) {
        return repository.findById(id);
    }
    
    @Override
    @Transactional
    public Estoque create(Estoque estoque) {
        repository.persist(estoque);
        return estoque;
    }

    @Override
    @Transactional

    public void update(Long id, EstoqueRequestDTO dto) {
        Estoque estoque = repository.findById(id);

        if(estoque == null) {
            throw new RuntimeException("Estoque não encontrado");
        }

        estoque.setQuantidadeAtual(dto.quantidadeAtual());

        if(dto.produtoId() != null) {
            Item produto = new Item() {};
            produto.setId(dto.produtoId());
            estoque.setProduto(produto);
        }
    }

    @Override
    @Transactional
    public void delete(Long id) {

        boolean removido = repository.deleteById(id);;

        if(!removido) {
            throw new RuntimeException("Estoque não encontrado");

        }

    }
}
