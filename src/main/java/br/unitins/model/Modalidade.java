package br.unitins.model;

public enum Modalidade {
    KICKBOXING(1L,"Kickboxing"),
    MMA(2L,"MMA"),
    BOXE(3L, "Boxe"),
    MUAYTHAI(4L, "Muay-Thai"),
    TAEKWONDO(5L, "Taekwondo");

    private final Long ID;
    private final String NOME;

    Modalidade(Long id, String nome) {
        this.ID = id;
        this.NOME = nome;
    }

    public Long getId() {
        return ID;
    }

    public String getNome() {
        return NOME;
    }
    
    public static Modalidade valueOf(long id) {
        for(Modalidade modalidade : Modalidade.values()) {
            if(modalidade.getId().equals(id)) return modalidade;
        }
        return null;
    }
}
