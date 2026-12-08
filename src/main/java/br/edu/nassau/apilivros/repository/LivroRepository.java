package br.edu.nassau.apilivros.repository;

import br.edu.nassau.apilivros.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {}
