package br.com.alura.Literalura.repository;

import br.com.alura.Literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    Autor findByNome(String nome);
    List<Autor> findByAnoDeNascimentoLessThanEqualAndAnoDeFalecimentoGreaterThanEqual(int ano1, int ano2);

}
