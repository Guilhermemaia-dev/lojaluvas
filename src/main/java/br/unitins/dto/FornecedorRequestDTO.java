package br.unitins.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

public record FornecedorRequestDTO(
    @NotBlank(message = "O nome do fornecedor é obrigatório")
    @Size(min = 3, max = 150, message = "O nome do fornecedor deve conter entre 3 e 150 caracteres")
    String nome,

    @NotBlank(message = "O telefone do fornecedor é obrigatório")
    @Pattern(regexp = "^\\(?\\d{2}\\)?\\s?9?\\d{4}-?\\d{4}$", message = "O telefone deve estar no formato válido")
    String telefone
) {
}
