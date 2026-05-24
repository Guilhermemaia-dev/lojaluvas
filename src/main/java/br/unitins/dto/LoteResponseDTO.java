package br.unitins.dto;

import java.time.LocalDate;

public record LoteResponseDTO(
    Long id,
    LocalDate dataEntrada,
    Integer quantidadeInicial,
    Long produtoId,
    Long fornecedorId
) {}
