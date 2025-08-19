package br.com.alura.Literalura;

import br.com.alura.Literalura.principal.Principal;
import br.com.alura.Literalura.repository.AutorRepository;
import br.com.alura.Literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TesteGutendexApplication implements CommandLineRunner {

	@Autowired
	private LivroRepository livroRepository;
	@Autowired
	private AutorRepository autorRepository;

	public static void main(String[] args) {
		SpringApplication.run(TesteGutendexApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Principal principal = new Principal(livroRepository, autorRepository);
		principal.mostrarMenu();



//		var consumoAPI = new ConsumoAPI();
//		var json = consumoAPI.obterDados("https://gutendex.com/books/?search=dom+casmurro");
//		System.out.println(json);
//		ConverteDados conversor = new ConverteDados();
//		var dados = conversor.obterDados(json, Dados.class);
//		System.out.println(dados.resultados());
	}
}
