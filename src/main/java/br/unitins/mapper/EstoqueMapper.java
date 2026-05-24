package br.unitins.mapper;

import br.unitins.dto.EstoqueRequestDTO;
import br.unitins.dto.EstoqueResponseDTO;
import br.unitins.model.Estoque;
import br.unitins.model.Item;

public class EstoqueMapper {

    public static Estoque toEntity (EstoqueRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Estoque estoque = new Estoque();
        estoque.setQuantidadeAtual(dto.quantidadeAtual());
        if(dto.produtoId() != null) {
            Item produto = new Item() {};
            produto.setId(dto.produtoId());
            estoque.setProduto(produto);
        }
        return estoque;
    } 

    public static EstoqueResponseDTO toResponseDTO(Estoque estoque) {
        if (estoque == null) return null;

        return new EstoqueResponseDTO(estoque.getId(), 
        estoque.getQuantidadeAtual(),
        estoque.getProduto() != null ? estoque.getProduto().getId() : null);
    }

}