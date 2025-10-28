package br.com.calixto.arquitetura_teste.exception;

public class ProdutoJaCadastradoException extends RuntimeException {
    public ProdutoJaCadastradoException(String message) {
        super(message);
    }
}
