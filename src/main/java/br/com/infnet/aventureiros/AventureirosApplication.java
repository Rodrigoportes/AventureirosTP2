package br.com.infnet.aventureiros;

import br.com.infnet.aventureiros.repository.OrganizacaoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AventureirosApplication {

	public static void main(String[] args) {
		SpringApplication.run(AventureirosApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(OrganizacaoRepository repository) {
		return (args) -> {
			System.out.println("Sistema iniciado com sucesso!");
		};
	}
}
