package br.unitins.service;

import java.util.List;

import br.unitins.model.Movimentacao;

public interface MovimentacaoService {
    List<Movimentacao> findAll();

    Movimentacao findById(Long id);

    List<Movimentacao> findByTipo(String tipo);

    Movimentacao create(Movimentacao movimentacao);

    void update(Long id, Movimentacao movimentacao);

    void delete(Long id);
    
}
