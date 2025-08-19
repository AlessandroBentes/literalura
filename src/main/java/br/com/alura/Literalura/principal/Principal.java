package br.com.alura.Literalura.principal;

import br.com.alura.Literalura.model.*;
import br.com.alura.Literalura.repository.AutorRepository;
import br.com.alura.Literalura.repository.LivroRepository;
import br.com.alura.Literalura.service.ConsumoAPI;
import br.com.alura.Literalura.service.ConverteDados;
import br.com.alura.Literalura.model.Dados;
import br.com.alura.Literalura.model.DadosLivro;

import java.util.*;

public class Principal {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    private static final String URL_BASE = "https://gutendex.com/books/";
    private ConsumoAPI consumoAPI= new ConsumoAPI();
    private ConverteDados conversor = new ConverteDados();
    private Scanner leitura = new Scanner(System.in);
    private String json;

    private List<Livro> livros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();

    private String menu = """
            =============================================
            Escolha o número da opção:
            
            1 - Buscar livro pelo título
            2 - Listar livros registrados
            3 - Listar autores registrados
            4 - Listar autores vivos em um determinado ano
            5 - Listar livros em um determminado idioma
            0 - Sair
            
            =============================================
            """;

    public Principal(LivroRepository livroRepository, AutorRepository autorRepository)
    {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }


    public void mostrarMenu()
    {

        var opcaoEscolhida = -1;
        while (opcaoEscolhida != 0)
        {
            json = consumoAPI.obterDados(URL_BASE);
            System.out.println(menu);

            try
            {
                opcaoEscolhida = leitura.nextInt();
            }
            catch (Exception e)
            {
              e.getMessage();
            }

            leitura.nextLine();
            switch (opcaoEscolhida)
            {
                case 1 -> buscarLivroPorTitulo();
                case 2 -> listarLivrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 4 -> listarAutoresVivosEmDeterminadoAno();
                case 5 -> listarLivrosEmDetermminadoIdioma();
                case 0 -> System.out.println("Programa Finalizado...");
                default -> System.out.println("Opção inválida!!!");
            }

        }


    }

    private void buscarLivroPorTitulo()
    {

        var dadosLivro = obterDadosLivro();
        //System.out.println(dadosLivro);
        if(dadosLivro != null)
        {
            var dadosAutor = dadosLivro.autor().get(0);
            var livro = new Livro();
            var autorExistente = autorRepository.findByNome(dadosAutor.nome());
            if(autorExistente != null)
            {
                for (Livro l : autorExistente.getLivro())
                {
                    if (l.getTitulo().toUpperCase().equals(dadosLivro.titulo().toUpperCase()))
                    {
                        System.out.println("\n>>> Livro já cadastrado para esse autor");
                        return;
                    }
                }

                livro.setTitulo(dadosLivro.titulo());
                livro.setIdioma(dadosLivro.idioma().get(0));
                livro.setNumeroDeDownloads(dadosLivro.numeroDeDownloads());
                livro.setAutor(autorExistente);
                autorExistente.getLivro().add(livro);

            } else {
                     var novoAutor = new Autor(dadosAutor);
                     livro = new Livro(dadosLivro, novoAutor);
                     autorRepository.save(novoAutor);
                   }
            try
            {
                livroRepository.save(livro);
                //System.out.println(livro);
            }
            catch (Exception e)
            {
                System.out.println("Livro já consta no Banco de Dados!!!");
            }
        }
    }

    private DadosLivro obterDadosLivro()
    {
        System.out.println("Digite o nome do livro:");
        var nomeDoLivro = leitura.nextLine();

        json = consumoAPI.obterDados(URL_BASE+"?search="+nomeDoLivro.replace(" ", "+"));

        var dadosBusca = conversor.obterDados(json, Dados.class);
        Optional<DadosLivro> dadosLivro = dadosBusca.resultados().stream()
                .filter( l -> l.titulo().toUpperCase().contains(nomeDoLivro.toUpperCase())).findFirst();

        if (dadosLivro.isPresent())
        {
            return dadosLivro.get();
        } else
        {
            return null;
        }

    }

    private void listarLivrosRegistrados(){
        livros = livroRepository.findAll();
        livros.stream()
                .sorted(Comparator.comparing(Livro::getTitulo))
                .forEach(System.out::println);
    }

    private void listarAutoresRegistrados(){
        autores = autorRepository.findAll();
        autores.stream()
                .sorted(Comparator.comparing(Autor::getNome))
                .forEach(System.out::println);

    }

    private void listarAutoresVivosEmDeterminadoAno() {
       System.out.println("Informe o Ano: ");
       var ano = leitura.nextLine();

       List<Autor> autorVivoNoAno = autorRepository.findByAnoDeNascimentoLessThanEqualAndAnoDeFalecimentoGreaterThanEqual(Integer.valueOf(ano),Integer.valueOf(ano));

       if (!autorVivoNoAno.isEmpty())
       {
           autorVivoNoAno.stream()
                         .sorted(Comparator.comparing(Autor::getNome))
                        .forEach(System.out::println);
      } else {
                System.out.println("Autores não encontrados vivos no ano informado.");
              }

    }

    private void listarLivrosEmDetermminadoIdioma(){
        String opcaoidioma = """
            
            Escolha um Idioma:
            
            es - Espanhol
            en - Inglês
            fr - Francês
            pt - Portugês
            
            
            """;
        System.out.println(opcaoidioma);
        var idiomaescolhido = leitura.nextLine();

        List<Livro> livrosobtidos = livroRepository.findByIdioma(idiomaescolhido);

        if (!livrosobtidos.isEmpty())
        {
            livrosobtidos.stream()
                    .sorted(Comparator.comparing(Livro::getTitulo))
                    .forEach(System.out::println);
        } else {
                  System.out.println("Livros não encontrados para o idioma informado.");
               }


    }

}
