package br.com.alura.literalura.models;

import br.com.alura.literalura.DTO.AutorDTO;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "autor")
public class AutorModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nome;
    private Integer anoDeNascimento;
    private Integer anoDeFalecimento;

    @ManyToMany(mappedBy = "autores", fetch = FetchType.LAZY)
    private List<LivroModel> livros = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getAnoDeNascimento() {
        return anoDeNascimento;
    }

    public void setAnoDeNascimento(Integer anoDeNascimento) {
        this.anoDeNascimento = anoDeNascimento;
    }

    public Integer getAnoDeFalecimento() {
        return anoDeFalecimento;
    }

    public void setAnoDeFalecimento(Integer anoDeFalecimento) {
        this.anoDeFalecimento = anoDeFalecimento;
    }

    public List<LivroModel> getLivros() {
        return livros;
    }

    public void setLivros(List<LivroModel> livros) {
        this.livros = livros;
    }

    public AutorModel() {}

    public AutorModel(AutorDTO dados) {
        this.nome = dados.nome();
        this.anoDeNascimento = dados.anoDeNascimento();
        this.anoDeFalecimento = dados.anoDeFalecimento();
    }

    @Override
    public String toString() {
        return ("\nNome: " + getNome() +
                "\nAno de nascimento: " + getAnoDeNascimento() +
                "\nAno de falecimento: " + getAnoDeFalecimento());
    }
}
