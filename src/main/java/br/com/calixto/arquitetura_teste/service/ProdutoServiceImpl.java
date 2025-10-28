package br.com.calixto.arquitetura_teste.service;

import br.com.calixto.arquitetura_teste.dto.request.ProdutoRequest;
import br.com.calixto.arquitetura_teste.dto.response.ProdutoResponse;
import br.com.calixto.arquitetura_teste.exception.ProdutoJaCadastradoException;
import br.com.calixto.arquitetura_teste.exception.ProdutoNaoEncontradoException;
import br.com.calixto.arquitetura_teste.mapper.ProdutoMapper;
import br.com.calixto.arquitetura_teste.model.Produto;
import br.com.calixto.arquitetura_teste.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoServiceImpl implements IProdutoService{

    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper mapper;

    public ProdutoServiceImpl(ProdutoRepository produtoRepository, ProdutoMapper mapper) {
        this.produtoRepository = produtoRepository;
        this.mapper = mapper;
    }

    @Override
    public ProdutoResponse save(ProdutoRequest produtoRequest) {
        if (produtoRepository.existsByNome(produtoRequest.nome())){
            throw new ProdutoJaCadastradoException("Produto com o nome: "+produtoRequest.nome()+ "já foi cadastrado!");
        }

        Produto p = mapper.toEntity(produtoRequest);
        var produto = produtoRepository.save(p);
        return mapper.toDtoResponse(produto);
    }

    @Override
    public List<ProdutoResponse> findAll() {
        return produtoRepository.findAll()
                .stream()
                .map(mapper::toDtoResponse)
                .toList();
    }

    @Override
    public ProdutoResponse findByExistsNome(String nome) {
        return null;
    }

    @Override
    public ProdutoResponse update(Integer id, ProdutoRequest produtoRequest) {
        return null;
    }

    @Override
    public ProdutoResponse findById(Integer id) {
        var produto = produtoRepository.findById(id).orElseThrow(() -> new ProdutoNaoEncontradoException("Produto com ID: "+id + "não foi encontrado!"));
        return mapper.toDtoResponse(produto);
    }
}
