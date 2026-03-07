package br.com.alura.literalura.repository;

import br.com.alura.literalura.models.AutorModel;
import br.com.alura.literalura.models.LivroModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LivroRepository extends JpaRepository<LivroModel, Long> {
    @Query("SELECT l FROM LivroModel l WHERE l.linguagem = :linguagemBusca")
    List<LivroModel> findLivroPorLinguagem(@Param("linguagemBusca") String linguagemBusca);
}
