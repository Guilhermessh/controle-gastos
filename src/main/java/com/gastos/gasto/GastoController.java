package com.gastos.gasto;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/gastos")
public class GastoController {

    private final GastoRepository repository;

    public GastoController(GastoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Gasto> listar(@RequestParam(required = false) Categoria categoria) {
        if (categoria != null) {
            return repository.findByCategoria(categoria);
        }
        return repository.findAll();
    }

    @GetMapping("/total")
    public TotalDoMes totalDoMes(@RequestParam YearMonth mes) {
        BigDecimal total = repository.somarPorPeriodo(mes.atDay(1), mes.atEndOfMonth());
        return new TotalDoMes(mes, total);
    }

    @GetMapping("/{id}")
    public Gasto buscar(@PathVariable Long id) {
        return buscarOuErro(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Gasto cadastrar(@RequestBody @Valid Gasto gasto) {
        return repository.save(gasto);
    }

    @PutMapping("/{id}")
    public Gasto editar(@PathVariable Long id, @RequestBody @Valid Gasto dados) {
        Gasto gasto = buscarOuErro(id);
        gasto.setDescricao(dados.getDescricao());
        gasto.setValor(dados.getValor());
        gasto.setData(dados.getData());
        gasto.setCategoria(dados.getCategoria());
        return repository.save(gasto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void apagar(@PathVariable Long id) {
        Gasto gasto = buscarOuErro(id);
        repository.delete(gasto);
    }

    // usado nas rotas que recebem id: se não achar, responde 404
    private Gasto buscarOuErro(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
