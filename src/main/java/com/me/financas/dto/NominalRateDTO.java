package com.me.financas.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;

public record NominalRateDTO( @JsonFormat(shape = JsonFormat.Shape.STRING)BigDecimal result) {
}
