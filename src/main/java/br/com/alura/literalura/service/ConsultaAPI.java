package br.com.alura.literalura.service;

import br.com.alura.literalura.DTO.DadosBusca;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class ConsultaAPI {

    private final HttpClient client = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.ALWAYS)
            .build();

    public DadosBusca buscarLivro(String nomeLivro) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://gutendex.com/books?search=" + nomeLivro))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        ObjectMapper mapper = new ObjectMapper();
        String json =  response.body();
        DadosBusca dados = mapper.readValue(json, DadosBusca.class);

        return dados;
    }
}
