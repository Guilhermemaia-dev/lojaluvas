package br.unitins.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EstoqueRequestDTO(
    @NotNull(message = "A quantidade atual é obrigatória")
    @Positive(message = "A quantidade atual deve ser um valor positivo")
    Integer quantidadeAtual,

    @NotNull(message = "O ID do produto é obrigatório")
    @Positive(message = "O ID do produto deve ser um valor positivo")
    Long produtoId
) {}
