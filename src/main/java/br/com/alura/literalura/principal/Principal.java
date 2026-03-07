package br.com.alura.literalura.principal;

import br.com.alura.literalura.DTO.LivroDTO;
import br.com.alura.literalura.models.AutorModel;
import br.com.alura.literalura.models.LivroModel;
import br.com.alura.literalura.repository.AutorRepository;
import br.com.alura.literalura.repository.LivroRepository;
import br.com.alura.literalura.service.ConsultaAPI;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class Principal {

    Scanner leitura = new Scanner(System.in);
    Integer opcao = -1;

    private final ConsultaAPI consultaAPI;
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public Principal(ConsultaAPI consultaAPI, LivroRepository livroRepository, AutorRepository autorRepository) {
        this.consultaAPI = consultaAPI;
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public void exibeMenu() throws Exception {
        var menu = """
                \n+++ Digite o número de uma opção abaixo +++
                1 - Buscar livro pelo título
                2 - Listar livros registrados
                3 - Listar autores registrados
                4 - Listar autores vivos em um determinado ano
                5 - Listar livros em um determinado idioma
                
                0 - Sair
                """;
        while (opcao != 0) {
            System.out.println(menu);
            try {
                opcao = Integer.parseInt(leitura.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("\n!!! Digite apenas números !!!\n");
                opcao = -1;
            }

            switch (opcao) {
                case 1:
                    buscarLivroPeloTitulo();
                    break;
                case 2:
                    listarLivroPeloTitulo();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosAno();
                    break;
                case 5:
                    listarLivrosPeloIdioma();
                    break;
                case 0:
                    System.out.println("\nFinalizando aplicação...\n");
                    break;
                default:
                    System.out.println("\n!!! Opção inválida !!!\n");
                    break;
            }
        }
    }

    public void buscarLivroPeloTitulo() throws Exception {
        System.out.println("\nInforme o nome do livro:");
        String nomeLivro = leitura.nextLine().trim().toLowerCase().replace(" ", "+");

        List<LivroDTO> livros = consultaAPI.buscarLivro(nomeLivro).resultados();

        if (livros.isEmpty()) {
            System.out.println("\nNenhum livro encontrado!");
            return;
        }

        LivroDTO livroDTO = livros.getFirst();
        LivroModel livroModel = new LivroModel(livroDTO);
        AutorModel autorModel = new AutorModel(livroDTO.autores().getFirst());

        livroModel.getAutores().add(autorModel);
        System.out.println(livroModel);

        System.out.println("\nDeseja adicionar esse livro na lista? S/N");
        String escolha = leitura.nextLine().toLowerCase();

        if (escolha.contains("s")) {
            autorRepository.save(autorModel);
            livroRepository.save(livroModel);
        }
    }

    public void listarLivroPeloTitulo() {
        List<LivroModel> livros = livroRepository.findAll();
        livros.forEach(System.out::println);
    }

    public void listarAutoresRegistrados() {
        List<AutorModel> autor = autorRepository.findAll();
        autor.forEach(System.out::println);
    }

    public void listarAutoresVivosAno() {
        System.out.println("\nInforme o ano:");
        Integer anoBusca = leitura.nextInt();

        List<AutorModel> autores = autorRepository.findAutoresVivosNoAno(anoBusca);

        if (autores.isEmpty()) {
            System.out.println("\nNenhum autor encontrado para o ano " + anoBusca);
            return;
        }

        autores.forEach(System.out::println);
    }

    public void listarLivrosPeloIdioma() {
        System.out.println("\nInforme o idioma:");
        String linguagemBusca = leitura.nextLine();

        List<LivroModel> livro = livroRepository.findLivroPorLinguagem(linguagemBusca);

        if (livro.isEmpty()) {
            System.out.println("\nNenhum livro encontrado com o idioma " + linguagemBusca);
            return;
        }

        livro.forEach(System.out::println);
    }
}
