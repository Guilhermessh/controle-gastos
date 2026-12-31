package com.gastos.gasto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface GastoRepository extends JpaRepository<Gasto, Long> {

    List<Gasto> findByCategoria(Categoria categoria);

    // o coalesce devolve 0 quando não tem nenhum gasto no período
    @Query("select coalesce(sum(g.valor), 0) from Gasto g where g.data between :inicio and :fim")
    BigDecimal somarPorPeriodo(LocalDate inicio, LocalDate fim);
}
