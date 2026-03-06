package br.com.alura.literalura.repository;

import br.com.alura.literalura.models.LivroModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<LivroModel, Long> {
    LivroModel findLivroModelByTitle(String title);

}
