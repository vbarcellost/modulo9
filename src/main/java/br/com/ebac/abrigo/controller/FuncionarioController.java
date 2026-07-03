package br.com.ebac.abrigo.controller;

import br.com.ebac.abrigo.dto.FuncionarioRequest;
import br.com.ebac.abrigo.dto.FuncionarioResponse;
import br.com.ebac.abrigo.service.FuncionarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    public FuncionarioController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FuncionarioResponse cadastrar(@RequestBody @Valid FuncionarioRequest request) {
        return FuncionarioResponse.from(funcionarioService.cadastrar(request));
    }

    @GetMapping
    public List<FuncionarioResponse> listar() {
        return funcionarioService.listar().stream()
                .map(FuncionarioResponse::from)
                .toList();
    }
}
