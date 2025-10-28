package br.com.calixto.arquitetura_teste.dto.response;


public record ProdutoResponse(
        Integer id,
        String nome,
        String descricao,
        Double preco
) {
}
