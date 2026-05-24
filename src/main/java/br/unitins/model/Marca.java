package br.unitins.model;


import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity
public class Marca extends DefaultEntity {
    private String nome;
    
    @OneToMany(mappedBy = "marca")
    private List<Luva> luva;
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Luva> getLuva() {
        return luva;
    }

    public void setLuva(List<Luva> luva) {
        this.luva = luva;
    }
    
}
