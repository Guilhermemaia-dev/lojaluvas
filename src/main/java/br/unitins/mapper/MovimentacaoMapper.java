package br.unitins.mapper;

import br.unitins.model.Movimentacao;
import br.unitins.model.Estoque;
import br.unitins.model.TipoMovimentacao;
import br.unitins.dto.MovimentacaoRequestDTO;
import br.unitins.dto.MovimentacaoResponseDTO;

public class MovimentacaoMapper {
    
    public static Movimentacao toEntity(MovimentacaoRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Movimentacao mov = new Movimentacao();
        mov.setQuantidade(dto.quantidade());
        if (dto.tipo() != null) {
            try {
                mov.setTipo(TipoMovimentacao.valueOf(dto.tipo().toUpperCase())); }
                catch (IllegalArgumentException e) {
                    throw new RuntimeException("Tipo de movimentação inválida");
                }
            }

        if(dto.estoqueId() != null) {
            Estoque estoque = new Estoque();
            estoque.setId(dto.estoqueId());
            mov.setEstoque(estoque);
        }

        return mov;
    }

    public static MovimentacaoResponseDTO toResponseDTO(Movimentacao mov) {
        if (mov == null) return null;

        return new MovimentacaoResponseDTO(
            mov.getId(),
            mov.getQuantidade(),
            mov.getTipo() != null ? mov.getTipo().name() : null,
            mov.getEstoque() != null ? mov.getEstoque().getId() : null

        );
    }
}



