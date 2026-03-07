package br.com.alura.literalura.repository;

import br.com.alura.literalura.models.AutorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AutorRepository extends JpaRepository<AutorModel, Long> {
    @Query("SELECT a FROM AutorModel a WHERE a.anoDeNascimento <= :anoBusca AND a.anoDeFalecimento >= :anoBusca")
    List<AutorModel> findAutoresVivosNoAno(@Param("anoBusca") Integer ano);
}
