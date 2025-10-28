package br.com.calixto.arquitetura_teste.service;

import br.com.calixto.arquitetura_teste.dto.request.ProdutoRequest;
import br.com.calixto.arquitetura_teste.dto.response.ProdutoResponse;
import jakarta.validation.Valid;

import java.util.List;


public interface IProdutoService {

     ProdutoResponse save(br.com.calixto.arquitetura_teste.dto.request.ProdutoRequest produtoRequest);
     List<ProdutoResponse> findAll();
     ProdutoResponse findByExistsNome(String nome);
    ProdutoResponse update(Integer id, ProdutoRequest produtoRequest);
    ProdutoResponse findById(Integer id);
}
