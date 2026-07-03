package br.com.ebac.abrigo.config;

import br.com.ebac.abrigo.dto.CachorroRequest;
import br.com.ebac.abrigo.dto.FuncionarioRequest;
import br.com.ebac.abrigo.dto.GatoRequest;
import br.com.ebac.abrigo.service.AnimalService;
import br.com.ebac.abrigo.service.FuncionarioService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner carregarDadosIniciais(FuncionarioService funcionarioService, AnimalService animalService) {
        return args -> {
            var ana = funcionarioService.cadastrar(new FuncionarioRequest("Ana Souza", "ana@abrigo.com"));
            var bruno = funcionarioService.cadastrar(new FuncionarioRequest("Bruno Lima", "bruno@abrigo.com"));

            animalService.cadastrarCachorro(new CachorroRequest(
                    "Thor",
                    "Vira-lata",
                    3,
                    LocalDate.now().minusDays(30),
                    ana.getId(),
                    "medio"
            ));

            animalService.cadastrarGato(new GatoRequest(
                    "Mingau",
                    "Siamese",
                    2,
                    LocalDate.now().minusDays(10),
                    ana.getId(),
                    true
            ));

            animalService.cadastrarGato(new GatoRequest(
                    "Luna",
                    "Vira-lata",
                    1,
                    LocalDate.now().minusDays(5),
                    bruno.getId(),
                    false
            ));
        };
    }
}
