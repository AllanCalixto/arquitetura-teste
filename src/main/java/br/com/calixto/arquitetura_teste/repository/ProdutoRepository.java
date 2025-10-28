package br.com.calixto.arquitetura_teste.repository;

import br.com.calixto.arquitetura_teste.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {
    boolean existsByNome( String nome);
}
