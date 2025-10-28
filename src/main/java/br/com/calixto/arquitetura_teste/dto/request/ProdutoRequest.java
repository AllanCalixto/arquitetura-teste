package br.com.calixto.arquitetura_teste.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProdutoRequest(
        @NotBlank
        String nome,
        @NotNull
        String descricao,
        @NotNull
        Double preco


) {

}
