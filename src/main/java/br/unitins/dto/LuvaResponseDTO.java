package br.unitins.dto;



public record LuvaResponseDTO(
    Long id,
    String corLuva,
    String tamanho,
    String tipo,
    String marca,
    String material,
    String modalidade
) {}