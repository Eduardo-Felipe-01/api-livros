package br.edu.nassau.apilivros.service;

import br.edu.nassau.apilivros.dto.LivroRequest;
import br.edu.nassau.apilivros.dto.LivroResponse;
import br.edu.nassau.apilivros.exception.LivroNaoEncontradoException;
import br.edu.nassau.apilivros.model.Livro;
import br.edu.nassau.apilivros.repository.LivroRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private static final Logger log = LoggerFactory.getLogger(LivroService.class);
    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public LivroResponse cadastrar(LivroRequest request) {
        log.info("Cadastrando novo livro: titulo='{}'", request.titulo());
        Livro livro = new Livro(request.titulo(), request.autor(), request.anoPublicacao(), request.preco());
        Livro salvo = repository.save(livro);
        return LivroResponse.fromEntity(salvo);
    }

    public List<LivroResponse> listar() {
        log.info("Listando todos os livros cadastrados");
        return repository.findAll().stream().map(LivroResponse::fromEntity).toList();
    }

    public LivroResponse buscarPorId(Long id) {
        log.info("Buscando livro por ID={}", id);
        Livro livro = repository.findById(id).orElseThrow(() -> new LivroNaoEncontradoException(id));
        return LivroResponse.fromEntity(livro);
    }

    public LivroResponse atualizar(Long id, LivroRequest request) {
        log.info("Atualizando livro ID={}", id);
        Livro livro = repository.findById(id).orElseThrow(() -> new LivroNaoEncontradoException(id));
        livro.setTitulo(request.titulo());
        livro.setAutor(request.autor());
        livro.setAnoPublicacao(request.anoPublicacao());
        livro.setPreco(request.preco());
        return LivroResponse.fromEntity(repository.save(livro));
    }

    public void remover(Long id) {
        log.info("Removendo livro ID={}", id);
        Livro livro = repository.findById(id).orElseThrow(() -> new LivroNaoEncontradoException(id));
        repository.delete(livro);
    }
}
