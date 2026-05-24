package br.unitins.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LoteRequestDTO(
    @NotNull(message = "A data de entrada é obrigatória")
    LocalDate dataEntrada,

    @NotNull(message = "A quantidade inicial é obrigatória")
    @Positive(message = "A quantidade inicial deve ser um valor positivo")
    Integer quantidadeInicial,

    @NotNull(message = "O ID do produto é obrigatório")
    @Positive(message = "O ID do produto deve ser um valor positivo")
    Long produtoId,

    @NotNull(message = "O ID do fornecedor é obrigatório")
    @Positive(message = "O ID do fornecedor deve ser um valor positivo")
    Long fornecedorId
) {
    
}
