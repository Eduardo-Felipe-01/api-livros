package br.edu.nassau.apilivros.dto;

import br.edu.nassau.apilivros.model.Livro;

public record LivroResponse(Long id, String titulo, String autor, Integer anoPublicacao, Double preco) {
    public static LivroResponse fromEntity(Livro livro) {
        return new LivroResponse(livro.getId(), livro.getTitulo(), livro.getAutor(), livro.getAnoPublicacao(), livro.getPreco());
    }
}
