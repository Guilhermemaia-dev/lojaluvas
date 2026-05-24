package br.unitins.mapper;

import br.unitins.dto.FornecedorRequestDTO;
import br.unitins.dto.FornecedorResponseDTO;
import br.unitins.model.Fornecedor;

public class FornecedorMapper {

    public static Fornecedor toEntity(FornecedorRequestDTO dto) {
        if (dto == null) return null;

        Fornecedor fornecedor = new Fornecedor();
        fornecedor.setNome(dto.nome());
        fornecedor.setTelefone(dto.telefone());

        return fornecedor;
    }

    public static FornecedorResponseDTO toResponseDTO(Fornecedor fornecedor) {
        if (fornecedor == null) return null;

        return new FornecedorResponseDTO(fornecedor.getId(),
        fornecedor.getNome(),
        fornecedor.getTelefone()
    );
    }
    
}
