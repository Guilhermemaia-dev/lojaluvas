package br.unitins.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MaterialRequestDTO(
    @NotBlank(message = "O nome do material é obrigatório")
    @Size(min = 3, max = 100, message = "O nome do material deve conter entre 3 e 100 caracteres")
    String nome
) {}