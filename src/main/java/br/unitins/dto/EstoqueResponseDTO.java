package br.unitins.dto;

public record EstoqueResponseDTO(
    Long id,
    Integer quantidadeAtual,
    Long produtoId 
) {}
