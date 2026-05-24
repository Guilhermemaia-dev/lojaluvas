package br.unitins.dto;

public record MovimentacaoResponseDTO(
    Long id,
    Integer quantidade,
    String tipo,
    Long estoqueId
) {}
