package br.unitins.service;

import java.util.List;

import br.unitins.dto.LoteRequestDTO;
import br.unitins.model.Fornecedor;
import br.unitins.model.Lote;
import br.unitins.model.Item;
import br.unitins.repository.LoteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class LoteServiceImpl implements LoteService {

    @Inject 
    LoteRepository repository;

    @Override
    public List<Lote> findAll() {
        return repository.listAll();
    }

    @Override
    public Lote findById(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public Lote create(Lote lote) {
        repository.persist(lote);
        return lote;
    }

    @Override
    @Transactional
    public void update(Long id, LoteRequestDTO dto) {
        Lote lote = repository.findById(id);

        if (lote == null) {
            throw new RuntimeException("Lote não encontrado");
        }

        lote.setDataEntrada((dto.dataEntrada()));
        lote.setQuantidadeInicial(dto.quantidadeInicial());

        if (dto.produtoId() != null) {
            Item produto = new Item() {};
            produto.setId(dto.produtoId());
            lote.setProduto(produto);
        }

        if(dto.fornecedorId() != null){
            Fornecedor fornecedor = new Fornecedor();
            fornecedor.setId(dto.fornecedorId());
            lote.setFornecedor(fornecedor);
        }
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new RuntimeException("Lote não encontrado");
        }
    }
    
}
