package br.unitins.model;

public enum CorLuva {
    PRETO(1L, "PRETO"),
    AZUL(2L, "AZUL"),
    BRANCO(3L, "BRANCO"),
    ROSA(4L, "ROSA"),
    VERDE(5L, "VERDE"),
    ROXO(6L, "ROXO"),
    VERMELHO(7L, "VERMELHO");

    private final Long ID;
    private final String NOME;

    CorLuva(Long id, String nome){
        this.ID = id;
        this.NOME = nome;
    }
    

    public Long getId() {
        return ID;
    }


    public String getNome() {
        return NOME;
    }


    public static CorLuva valueOf(long id ) {
        for(CorLuva corLuva : CorLuva.values()){
            if(corLuva.getId().equals(id)) return corLuva;
        }
        return null;
    }
}

    

