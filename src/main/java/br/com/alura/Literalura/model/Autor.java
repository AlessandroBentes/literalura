package br.com.alura.Literalura.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "autores")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String nome;
    private Integer anoDeNascimento;
    private Integer anoDeFalecimento;
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    private List<Livro> livros = new ArrayList<>();

    public Autor(){}

    public Autor(DadosAutor dadosAutor) {
        this.nome = String.valueOf(dadosAutor.nome());
        this.anoDeNascimento = Integer.valueOf(dadosAutor.anoDeNascimento());
        this.anoDeFalecimento = Integer.valueOf(dadosAutor.anoDeFalecimento());
        }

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

    public List<Livro> getLivro() {
        return livros;
    }

    public void setLivro(List<Livro> livros) {
        //livros.forEach(l -> l.setAutor(this));
        this.livros = livros;
    }

    private List<String> getTitulosDosLivros(){

        return livros.stream().map(Livro::getTitulo).collect(Collectors.toList());
    }

    @Override
    public String toString(){
        return
                " Autor= "+nome+
                "\n Ano de Nascimento= "+ anoDeNascimento+
                "\n Ano de Falecimento= "+anoDeFalecimento+
                "\n Livros= "+getTitulosDosLivros()+
                "\n\n";


    }
}
