package com.me.financas.service;

import com.me.financas.dto.EquivalentRateDTO;
import com.me.financas.dto.NominalRateDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class RateServiceTest {

private RateService rateService;

    @BeforeEach
    void setUp() {
        rateService = new RateService();
    }

    @Test
    void shouldConvertMonthlyRateCorrectly() {
        EquivalentRateDTO dto = mock(EquivalentRateDTO.class);

        when(dto.equivalentRate()).thenReturn(BigDecimal.valueOf(5)); // 5%
        when(dto.typeofTime()).thenReturn("month");
        when(dto.periodsPerMonth()).thenReturn(12);

        NominalRateDTO resultado = rateService.convertEquivalentToNominal(dto);

        // Aqui o valor esperado é aproximado, pode variar conforme fórmula
        assertEquals(BigDecimal.valueOf(79.59), resultado.result());
        verify(dto, times(1)).equivalentRate();
    }

    @Test
    void shouldConvertAnnualRateCorrectly() {
        EquivalentRateDTO dto = mock(EquivalentRateDTO.class);

        when(dto.equivalentRate()).thenReturn(BigDecimal.valueOf(5)); // 5%
        when(dto.typeofTime()).thenReturn("year");
        when(dto.periodsPerMonth()).thenReturn(1);

        NominalRateDTO resultado = rateService.convertEquivalentToNominal(dto);

        assertEquals(BigDecimal.valueOf(79.59).setScale(2), resultado.result());
    }


    @Test
    void shouldConvertDailyRateCorrectly() {
        EquivalentRateDTO dto = mock(EquivalentRateDTO.class);

        when(dto.equivalentRate()).thenReturn(BigDecimal.valueOf(5)); // 0.5% ao dia
        when(dto.typeofTime()).thenReturn("day");
        when(dto.periodsPerMonth()).thenReturn(30);

        NominalRateDTO resultado = rateService.convertEquivalentToNominal(dto);

        assertEquals(BigDecimal.valueOf(55.13), resultado.result());
    }

    @Test
    void shouldReturnZeroForInvalidType() {
        EquivalentRateDTO dto = mock(EquivalentRateDTO.class);

        when(dto.equivalentRate()).thenReturn(BigDecimal.valueOf(5));
        when(dto.typeofTime()).thenReturn("invalid");
        when(dto.periodsPerMonth()).thenReturn(10);

        NominalRateDTO resultado = rateService.convertEquivalentToNominal(dto);

        assertEquals(BigDecimal.valueOf(0), resultado.result());
    }
}