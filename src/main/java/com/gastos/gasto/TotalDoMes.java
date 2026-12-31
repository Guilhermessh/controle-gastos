package com.gastos.gasto;

import java.math.BigDecimal;
import java.time.YearMonth;

public record TotalDoMes(YearMonth mes, BigDecimal total) {
}
