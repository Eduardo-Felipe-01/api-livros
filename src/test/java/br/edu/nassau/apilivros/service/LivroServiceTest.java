package br.edu.nassau.apilivros.service;

import br.edu.nassau.apilivros.dto.LivroRequest;
import br.edu.nassau.apilivros.dto.LivroResponse;
import br.edu.nassau.apilivros.exception.LivroNaoEncontradoException;
import br.edu.nassau.apilivros.model.Livro;
import br.edu.nassau.apilivros.repository.LivroRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LivroServiceTest {

    @Mock
    private LivroRepository repository;

    @InjectMocks
    private LivroService service;

    @Test
    void deveCadastrarLivroValido() {
        // Arrange
        LivroRequest request = new LivroRequest("Algoritmos", "Carlos Souza", 2024, 75.0);
        Livro livroSalvo = new Livro("Algoritmos", "Carlos Souza", 2024, 75.0);
        livroSalvo.setId(1L);
        when(repository.save(any(Livro.class))).thenReturn(livroSalvo);

        // Act
        LivroResponse response = service.cadastrar(request);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Algoritmos", response.titulo());
        verify(repository).save(any(Livro.class));
    }

    @Test
    void deveBuscarLivroPorIdExistente() {
        // Arrange
        Livro livro = new Livro("Estruturas de Dados", "Ana Silva", 2023, 60.0);
        livro.setId(2L);
        when(repository.findById(2L)).thenReturn(Optional.of(livro));

        // Act
        LivroResponse response = service.buscarPorId(2L);

        // Assert
        assertEquals(2L, response.id());
        assertEquals("Estruturas de Dados", response.titulo());
        verify(repository).findById(2L);
    }

    @Test
    void deveLancarExcecaoQuandoBuscarLivroInexistente() {
        // Arrange
        when(repository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(LivroNaoEncontradoException.class, () -> service.buscarPorId(999L));
        verify(repository).findById(999L);
    }

    @Test
    void deveLancarExcecaoQuandoRemoverLivroInexistente() {
        // Arrange
        when(repository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(LivroNaoEncontradoException.class, () -> service.remover(999L));
        verify(repository, never()).delete(any());
    }
}
