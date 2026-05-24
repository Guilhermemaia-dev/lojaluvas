package br.unitins.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LuvaRequestDTO(
    @NotBlank(message = "A cor da luva é obrigatória")
    String corLuva,

    @NotBlank(message = "O tamanho da luva é obrigatório")
    String tamanho,

    @NotBlank(message = "O tipo da luva é obrigatório")
    String tipo,

    @NotNull(message = "O ID da marca é obrigatório")
    @Positive(message = "O ID da marca deve ser um valor positivo")
    Long marcaId,

    @NotNull(message = "O ID do material é obrigatório")
    @Positive(message = "O ID do material deve ser um valor positivo")
    Long materialId,

    @NotBlank(message = "A modalidade é obrigatória")
    String modalidade
) {}