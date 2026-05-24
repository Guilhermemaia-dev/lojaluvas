package br.unitins.model;

public enum TipoMovimentacao {
    ENTRADA(1L, "ENTRADA"),
    SAIDA(2L, "SAIDA"),
    AJUSTE(3L, "AJUSTE");

    private final Long ID;
    private final String NOME;

    TipoMovimentacao(Long id, String nome){
        this.ID = id;
        this.NOME = nome;
    }

    public Long getId() {
        return ID;
    }
    public String getNome() {
        return NOME;
    }
    public static TipoMovimentacao valueOf(Long id) {
        for(TipoMovimentacao tipo: TipoMovimentacao.values()) {
            if(tipo.getId().equals(id))
                return tipo;

        }
        return null;
    }
}
