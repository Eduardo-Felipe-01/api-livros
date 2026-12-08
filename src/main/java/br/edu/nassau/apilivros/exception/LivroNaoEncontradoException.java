package br.edu.nassau.apilivros.exception;

public class LivroNaoEncontradoException extends RuntimeException {
    public LivroNaoEncontradoException(Long id) {
        super("Livro nao encontrado com ID: " + id);
    }
}
