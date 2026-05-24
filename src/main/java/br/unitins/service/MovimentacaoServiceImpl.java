package br.unitins.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import br.unitins.model.Movimentacao;
import br.unitins.model.TipoMovimentacao;
import br.unitins.model.Estoque;
import br.unitins.repository.MovimentacaoRepository;
import br.unitins.repository.EstoqueRepository;

@ApplicationScoped
public class MovimentacaoServiceImpl implements MovimentacaoService {

    @Inject
    MovimentacaoRepository movimentacaoRepository;
    
    @Inject
    EstoqueRepository estoqueRepository;

    @Override 
    public Movimentacao findById(Long id) {
        return movimentacaoRepository.findById(id);
    }
    
    @Override
    public List<Movimentacao> findAll() {
        return movimentacaoRepository.listAll();
    }

    @Override
    public List<Movimentacao> findByTipo(String tipo) {
        return movimentacaoRepository.find("tipo", TipoMovimentacao.valueOf(tipo.toUpperCase())).list();
    }

    @Override
    @Transactional
    public Movimentacao create(Movimentacao mov) {

        Estoque estoque = estoqueRepository.findById(mov.getEstoque().getId());

        if (estoque == null) {
            throw new RuntimeException("Estoque não encontrado");
        }


        if (mov.getTipo() == TipoMovimentacao.ENTRADA) {
            estoque.setQuantidadeAtual(
                estoque.getQuantidadeAtual() + mov.getQuantidade()
            );
        }

        if (mov.getTipo() == TipoMovimentacao.SAIDA) {

            if (estoque.getQuantidadeAtual() < mov.getQuantidade()) {
                throw new RuntimeException("Estoque insuficiente");
            }

            estoque.setQuantidadeAtual(
                estoque.getQuantidadeAtual() - mov.getQuantidade()
            );
        }

        if (mov.getTipo() == TipoMovimentacao.AJUSTE) {
            estoque.setQuantidadeAtual(mov.getQuantidade());
        }

        estoqueRepository.persist(estoque);
        mov.setEstoque(estoque);

        movimentacaoRepository.persist(mov);

        return mov;
    }

    @Override
    @Transactional
    public void update(Long id, Movimentacao mov) {
        throw new RuntimeException("Atualização de movimentação não é permitida, pois afeta o estoque");
    }

    @Override
    @Transactional
    public void delete(Long id) {

        boolean removido = movimentacaoRepository.deleteById(id);

        if (!removido) {
            throw new RuntimeException("Movimentação não encontrada");
        }
    }
}