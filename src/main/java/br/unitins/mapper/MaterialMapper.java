package br.unitins.mapper;

import java.util.List;

import br.unitins.dto.MaterialRequestDTO;
import br.unitins.dto.MaterialResponseDTO;
import br.unitins.dto.LuvaResponseDTO;
import br.unitins.model.Material;

public class MaterialMapper {

    public static Material toEntity(MaterialRequestDTO dto) {
        if (dto == null) return null;

        Material material = new Material();
        material.setNome(dto.nome());

        return material;
    }

    public static MaterialResponseDTO toResponseDTO(Material material) {
        if (material == null) return null;

        List<LuvaResponseDTO> luvasDTO = null;

        if (material.getLuva() != null) {
            luvasDTO = material.getLuva()
                    .stream()
                    .map(LuvaMapper::toResponseDTO)
                    .toList();
        }

        return new MaterialResponseDTO(
                material.getId(),
                material.getNome(),
                luvasDTO
        );
    }
}