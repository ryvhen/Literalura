package br.com.alura.literalura.models;

import br.com.alura.literalura.DTO.LivroDTO;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "livro")
public class LivroModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(length = 1000)
    private String titulo;
    private String linguagem;
    private Integer numeroDownloads;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "tb_livro_autor",
            joinColumns = @JoinColumn(name = "livro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private List<AutorModel> autores = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getLinguagem() {
        return linguagem;
    }

    public void setLinguagem(String linguagem) {
        this.linguagem = linguagem;
    }

    public Integer getNumeroDownloads() {
        return numeroDownloads;
    }

    public void setNumeroDownloads(Integer numeroDownloads) {
        this.numeroDownloads = numeroDownloads;
    }

    public List<AutorModel> getAutores() {
        return autores;
    }

    public void setAutores(List<AutorModel> autores) {
        this.autores = autores;
    }

    public LivroModel() {}

    public LivroModel(LivroDTO dados) {
        this.titulo = dados.titulo();
        this.linguagem = dados.linguagem().getFirst();
        this.numeroDownloads = dados.numeroDownloads();
    }

    @Override
    public String toString() {
        return ("\nTítulo: " + getTitulo() +
                "\nAutor: " + getAutores().getFirst().getNome() +
                "\nLinguagem: " + getLinguagem() +
                "\nNumero de downloads: " + getNumeroDownloads());
    }
}
