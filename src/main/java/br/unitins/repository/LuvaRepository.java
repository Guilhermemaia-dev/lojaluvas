package br.unitins.repository;

import br.unitins.model.Luva;
import br.unitins.model.Modalidade;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LuvaRepository implements PanacheRepository<Luva> {

    public PanacheQuery<Luva> findByMarca(String marca) {
        return find("SELECT e FROM Luva e WHERE UPPER(e.marca.nome) LIKE UPPER(?1)", "%" + marca + "%");
    }

    public PanacheQuery<Luva> findByTamanho(String tamanho) {
        return find("SELECT e FROM Luva e WHERE UPPER(e.tamanho) = UPPER(?1)", tamanho);
    }

    public PanacheQuery<Luva> findByModalidade(String modalidade) {
        Modalidade modalidadeEnum = null;

        if (modalidade == null) return find("modalidade", (Modalidade) null);

        try {
            modalidadeEnum = Modalidade.valueOf(modalidade.toUpperCase());
        } catch (IllegalArgumentException e) {
            try {
                modalidadeEnum = Modalidade.valueOf(Long.parseLong(modalidade));
            } catch (Exception ignore) {
            }
        }

        if (modalidadeEnum != null) {
            return find("modalidade", modalidadeEnum);
        }

        return find("SELECT e FROM Luva e WHERE UPPER(e.modalidade) = UPPER(?1)", modalidade);
    }
    public PanacheQuery<Luva> findByCorLuva(String corLuva) {
        return find("SELECT e FROM Luva e WHERE UPPER(e.corLuva) = UPPER(?1)", corLuva);

    }

}
