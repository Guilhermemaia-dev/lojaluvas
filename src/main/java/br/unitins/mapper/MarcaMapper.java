package br.unitins.mapper;

import java.util.List;
import java.util.stream.Collectors;

import br.unitins.dto.MarcaRequestDTO;
import br.unitins.dto.MarcaResponseDTO;
import br.unitins.dto.LuvaResponseDTO;
import br.unitins.model.Marca;

public class MarcaMapper {

    public static Marca toEntity(MarcaRequestDTO dto) {
        if (dto == null) return null;

        Marca marca = new Marca();
        marca.setNome(dto.nome());

        return marca;
    }

    public static MarcaResponseDTO toResponseDTO(Marca marca) {
        if (marca == null) return null;

        List<LuvaResponseDTO> luvasDTO = null;

        if (marca.getLuva() != null) {
            luvasDTO = marca.getLuva()
                .stream()
                .map(LuvaMapper::toResponseDTO)
                .collect(Collectors.toList());
        }

        return new MarcaResponseDTO(
            marca.getId(),
            marca.getNome(),
            luvasDTO
        );
    }
}