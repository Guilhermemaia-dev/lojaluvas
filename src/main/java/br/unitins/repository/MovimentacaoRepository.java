package br.unitins.repository;

import br.unitins.model.Movimentacao;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MovimentacaoRepository implements PanacheRepository<Movimentacao> {
    public PanacheQuery<Movimentacao> findByTipo(String tipo) {
        return find("SELECT e FROM Movimentacao e WHERE UPPER(e.tipo) = UPPER(?1)", tipo);
    }

    public PanacheQuery<Movimentacao> findByQuantidade(Integer quantidade) {
        return find("SELECT e FROM Movimentacao e WHERE e.quantidade = ?1", quantidade);
    }


}
