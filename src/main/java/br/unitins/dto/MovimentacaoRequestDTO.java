package br.unitins.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record MovimentacaoRequestDTO(
    @NotNull(message = "A quantidade é obrigatória")
    @Positive(message = "A quantidade deve ser um valor positivo")
    Integer quantidade,

    @NotBlank(message = "O tipo de movimentação é obrigatório")
    String tipo,

    @NotNull(message = "O ID do estoque é obrigatório")
    @Positive(message = "O ID do estoque deve ser um valor positivo")
    Long estoqueId
) {}