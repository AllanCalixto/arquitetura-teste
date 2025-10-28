package br.com.calixto.arquitetura_teste.mapper;

import br.com.calixto.arquitetura_teste.dto.request.ProdutoRequest;
import br.com.calixto.arquitetura_teste.dto.response.ProdutoResponse;
import br.com.calixto.arquitetura_teste.model.Produto;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {

    public Produto toEntity(ProdutoRequest produtoRequest){
        if (produtoRequest == null){
            return null;
        }

        Produto produto = new Produto();
        produto.setNome(produtoRequest.nome());
        produto.setDescricao(produtoRequest.descricao());
        produto.setPreco(produtoRequest.preco());
        return produto;
    }

    public ProdutoRequest toDtoRequest(Produto produto){
        if (produto == null){
            return null;
        }

        return new ProdutoRequest(produto.getNome(), produto.getDescricao(), produto.getPreco());
    }

    public ProdutoResponse toDtoResponse(Produto produto) {
        if (produto == null){
            return null;
        }

        return new ProdutoResponse(produto.getId(), produto.getNome(), produto.getDescricao(), produto.getPreco());

    }
}
