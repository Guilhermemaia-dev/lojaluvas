package br.unitins.dto;

import java.util.List;

public record MaterialResponseDTO(
    Long id,
    String nome,
    List<LuvaResponseDTO> luvas

) {}