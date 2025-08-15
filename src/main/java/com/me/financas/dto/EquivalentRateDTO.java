package com.me.financas.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record EquivalentRateDTO(@NotNull @DecimalMin(value = "0.0", inclusive = false) BigDecimal equivalentRate, @NotNull int periodsPerMonth, String typeofTime) {
}
