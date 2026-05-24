package br.unitins.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity 
public class Luva extends Item{

    //atributos da Luva

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;

    @ManyToOne
    @JoinColumn(name = "material_id")
    private Material material;

    // Modalidade é enum, não entidade, portanto armazenada como string
    @Enumerated(EnumType.STRING)
    private Modalidade modalidade;

    private String tamanho;
    private String tipo;
    @Enumerated(EnumType.STRING)
    private CorLuva corLuva;


    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Material getMaterial() {
        return material;
    }

    public void setMaterial(Material material) {
        this.material = material;
    }

    public Modalidade getModalidade() {
        return modalidade;
    }

    public void setModalidade(Modalidade modalidade) {
        this.modalidade = modalidade;
    }

    public CorLuva getCorLuva() {
        return corLuva;
    }

    public void setCorLuva(CorLuva corLuva) {
        this.corLuva = corLuva;
    }



    

    
}
