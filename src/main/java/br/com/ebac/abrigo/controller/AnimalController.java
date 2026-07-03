package br.com.ebac.abrigo.controller;

import br.com.ebac.abrigo.dto.AnimalResponse;
import br.com.ebac.abrigo.dto.CachorroRequest;
import br.com.ebac.abrigo.dto.GatoRequest;
import br.com.ebac.abrigo.dto.ResgatesPorFuncionarioResponse;
import br.com.ebac.abrigo.service.AnimalService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/animais")
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @PostMapping("/cachorros")
    @ResponseStatus(HttpStatus.CREATED)
    public AnimalResponse cadastrarCachorro(@RequestBody @Valid CachorroRequest request) {
        return AnimalResponse.from(animalService.cadastrarCachorro(request));
    }

    @GetMapping("/cachorros")
    public List<AnimalResponse> listarCachorros() {
        return animalService.listarCachorros().stream()
                .map(AnimalResponse::from)
                .toList();
    }

    @PostMapping("/gatos")
    @ResponseStatus(HttpStatus.CREATED)
    public AnimalResponse cadastrarGato(@RequestBody @Valid GatoRequest request) {
        return AnimalResponse.from(animalService.cadastrarGato(request));
    }

    @GetMapping("/gatos")
    public List<AnimalResponse> listarGatos() {
        return animalService.listarGatos().stream()
                .map(AnimalResponse::from)
                .toList();
    }

    @GetMapping("/resgates-por-funcionario")
    public List<ResgatesPorFuncionarioResponse> contarResgatesPorFuncionario(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim
    ) {
        return animalService.contarResgatesPorFuncionario(dataInicio, dataFim);
    }
}
