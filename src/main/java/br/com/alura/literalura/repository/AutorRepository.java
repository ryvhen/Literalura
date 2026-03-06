package br.com.alura.literalura.repository;

import br.com.alura.literalura.models.AutorModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<AutorModel, Long> {
    AutorModel findAutorModelByTile(String title);
}
