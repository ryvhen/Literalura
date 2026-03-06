package br.com.alura.literalura.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AutorDTO(@JsonProperty("name") String nome,
                       @JsonProperty("birth_year") Integer anoDeNascimento,
                       @JsonProperty("death_year") Integer anoDeFalecimento) {
}
