package br.unitins.mapper;

import br.unitins.dto.LoteRequestDTO;
import br.unitins.dto.LoteResponseDTO;
import br.unitins.model.Fornecedor;
import br.unitins.model.Lote;
import br.unitins.model.Item;

public class LoteMapper {

    public static Lote toEntity (LoteRequestDTO dto) {
        if (dto == null) return null;

        Lote lote = new Lote();
        lote.setDataEntrada(dto.dataEntrada());
        lote.setQuantidadeInicial(dto.quantidadeInicial());

        if(dto.produtoId() != null) {
            Item produto = new Item() {};
            produto.setId(dto.produtoId());
            lote.setProduto(produto);
        }
        if (dto.fornecedorId() != null) {
            Fornecedor fornecedor = new Fornecedor();
            fornecedor.setId(dto.fornecedorId());
            lote.setFornecedor(fornecedor);
        }
        return lote;
    }
    
    public static LoteResponseDTO toResponseDTO(Lote lote) {
        if(lote == null) return null;

        return new LoteResponseDTO(lote.getId(),
        lote.getDataEntrada(),
        lote.getQuantidadeInicial(),
        lote.getProduto() != null ? lote.getProduto().getId() : null,
        lote.getFornecedor() != null ? lote.getFornecedor().getId() : null
    );

    }
    
}
