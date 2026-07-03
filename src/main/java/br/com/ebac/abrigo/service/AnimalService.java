package br.com.ebac.abrigo.service;

import br.com.ebac.abrigo.domain.Cachorro;
import br.com.ebac.abrigo.domain.Funcionario;
import br.com.ebac.abrigo.domain.Gato;
import br.com.ebac.abrigo.dto.CachorroRequest;
import br.com.ebac.abrigo.dto.GatoRequest;
import br.com.ebac.abrigo.dto.ResgatesPorFuncionarioResponse;
import br.com.ebac.abrigo.exception.RegraDeNegocioException;
import br.com.ebac.abrigo.repository.AnimalRepository;
import br.com.ebac.abrigo.repository.CachorroRepository;
import br.com.ebac.abrigo.repository.GatoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class AnimalService {

    private static final long INTERVALO_MAXIMO_EM_DIAS = 365;

    private final AnimalRepository animalRepository;
    private final CachorroRepository cachorroRepository;
    private final GatoRepository gatoRepository;
    private final FuncionarioService funcionarioService;

    public AnimalService(
            AnimalRepository animalRepository,
            CachorroRepository cachorroRepository,
            GatoRepository gatoRepository,
            FuncionarioService funcionarioService
    ) {
        this.animalRepository = animalRepository;
        this.cachorroRepository = cachorroRepository;
        this.gatoRepository = gatoRepository;
        this.funcionarioService = funcionarioService;
    }

    public Cachorro cadastrarCachorro(CachorroRequest request) {
        Funcionario funcionario = funcionarioService.buscarPorId(request.funcionarioId());
        Cachorro cachorro = new Cachorro();
        preencherDadosComuns(cachorro, request.nome(), request.raca(), request.idade(), request.dataResgate(), funcionario);
        cachorro.setPorte(request.porte());
        return cachorroRepository.save(cachorro);
    }

    public Gato cadastrarGato(GatoRequest request) {
        Funcionario funcionario = funcionarioService.buscarPorId(request.funcionarioId());
        Gato gato = new Gato();
        preencherDadosComuns(gato, request.nome(), request.raca(), request.idade(), request.dataResgate(), funcionario);
        gato.setFivFelvNegativo(request.fivFelvNegativo());
        return gatoRepository.save(gato);
    }

    public List<Cachorro> listarCachorros() {
        return cachorroRepository.findAll();
    }

    public List<Gato> listarGatos() {
        return gatoRepository.findAll();
    }

    public List<ResgatesPorFuncionarioResponse> contarResgatesPorFuncionario(LocalDate dataInicio, LocalDate dataFim) {
        validarIntervalo(dataInicio, dataFim);
        return animalRepository.contarResgatesPorFuncionario(dataInicio, dataFim);
    }

    private void preencherDadosComuns(
            br.com.ebac.abrigo.domain.Animal animal,
            String nome,
            String raca,
            Integer idade,
            LocalDate dataResgate,
            Funcionario funcionario
    ) {
        animal.setNome(nome);
        animal.setRaca(raca);
        animal.setIdade(idade);
        animal.setDataResgate(dataResgate);
        animal.setFuncionarioResponsavel(funcionario);
    }

    private void validarIntervalo(LocalDate dataInicio, LocalDate dataFim) {
        if (dataInicio.isAfter(dataFim)) {
            throw new RegraDeNegocioException("A data inicial deve ser anterior ou igual a data final.");
        }

        long dias = ChronoUnit.DAYS.between(dataInicio, dataFim);
        if (dias > INTERVALO_MAXIMO_EM_DIAS) {
            throw new RegraDeNegocioException("O intervalo maximo permitido para consulta e de um ano.");
        }
    }
}
