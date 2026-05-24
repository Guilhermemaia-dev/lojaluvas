package br.unitins.mapper;

import br.unitins.dto.LuvaRequestDTO;
import br.unitins.dto.LuvaResponseDTO;
import br.unitins.model.CorLuva;
import br.unitins.model.Luva;
import br.unitins.model.Modalidade;

public class LuvaMapper {

    public static Luva toEntity(LuvaRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        Luva luva = new Luva();

        luva.setTamanho(dto.tamanho());
        luva.setTipo(dto.tipo());

        if (dto.corLuva() != null) {
            luva.setCorLuva(CorLuva.valueOf(dto.corLuva().toUpperCase()));
        }

        if (dto.modalidade() != null) {
            luva.setModalidade(Modalidade.valueOf(dto.modalidade().toUpperCase()));
        }

        return luva;
    }

    public static LuvaResponseDTO toResponseDTO(Luva luva) {
        if (luva == null) {
            return null;
        }

        String marca = luva.getMarca() != null ? luva.getMarca().getNome() : null;
        String material = luva.getMaterial() != null ? luva.getMaterial().getNome() : null;
        String modalidade = luva.getModalidade() != null ? luva.getModalidade().getNome() : null;

        return new LuvaResponseDTO(
            luva.getId(),
            luva.getCorLuva() != null ? luva.getCorLuva().name() : null,
            luva.getTamanho(),
            luva.getTipo(),
            marca,
            material,
            modalidade
        );
    }
}

