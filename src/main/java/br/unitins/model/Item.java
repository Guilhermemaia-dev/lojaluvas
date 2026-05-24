package br.unitins.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OneToMany;

@Entity
@Inheritance(strategy = jakarta.persistence.InheritanceType.JOINED) 
public abstract class Item extends DefaultEntity {

    private String nome;
    private String descricao;

    @OneToOne(mappedBy = "produto")
    private Estoque estoque;

    @OneToMany(mappedBy = "produto")
    private List<Lote> lotes;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Estoque getEstoque() {
        return estoque;
    }

    public void setEstoque(Estoque estoque) {
        this.estoque = estoque;
    }

    public List<Lote> getLotes() {
        return lotes;
    }

    public void setLotes(List<Lote> lotes) {
        this.lotes = lotes;
    }
}
