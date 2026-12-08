package br.edu.nassau.apilivros.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LivroRequest(
        @NotBlank(message = "Titulo e obrigatorio") String titulo,
        @NotBlank(message = "Autor e obrigatorio") String autor,
        @NotNull(message = "Ano de publicacao e obrigatorio") Integer anoPublicacao,
        @NotNull(message = "Preco e obrigatorio") @Positive(message = "Preco deve ser positivo") Double preco
) {}
