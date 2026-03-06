package br.com.alura.literalura.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosBusca(@JsonProperty("results") List<LivroDTO> resultados) {
}
