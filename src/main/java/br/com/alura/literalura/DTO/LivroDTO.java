package br.com.alura.literalura.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record LivroDTO (@JsonProperty("title") String titulo,
                        @JsonProperty("languages") List<String> linguagem,
                        @JsonProperty("download_count") Integer numeroDownloads,
                        @JsonProperty("authors") List<AutorDTO> autores){
}
