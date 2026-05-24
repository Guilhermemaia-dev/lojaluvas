package br.unitins.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MarcaRequestDTO (
    @NotBlank(message = "O nome da marca é obrigatório")
    @Size(min = 3, max = 100, message = "O nome da marca deve conter entre 3 e 100 caracteres")
    String nome,

    @NotNull(message = "O ID da luva é obrigatório")
    @Positive(message = "O ID da luva deve ser um valor positivo")
    Long idLuva
){
    
}
