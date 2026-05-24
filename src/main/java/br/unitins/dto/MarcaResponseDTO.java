package br.unitins.dto;

import java.util.List;

public record MarcaResponseDTO(
    Long id,
    String nome,
    List<LuvaResponseDTO> luvas
) {}