package com.me.financas.service;

import com.me.financas.dto.EquivalentRateDTO;
import com.me.financas.dto.NominalRateDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class RateService {

    public NominalRateDTO convertEquivalentToNominal(EquivalentRateDTO rateDTO) {

        // Converte % para decimal
        BigDecimal taxaDecimal = rateDTO.equivalentRate()
                .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);

        BigDecimal base = BigDecimal.ONE.add(taxaDecimal);

        if (rateDTO.typeofTime().equalsIgnoreCase("month"))
            return new NominalRateDTO(convertByMonth(rateDTO, base));

        if (rateDTO.typeofTime().equalsIgnoreCase("year"))
            return new NominalRateDTO(convertByYear(rateDTO, base));

        if (rateDTO.typeofTime().equalsIgnoreCase("day"))
            return new NominalRateDTO(convertByDay(rateDTO, base));

        return new NominalRateDTO(BigDecimal.ZERO);
    }


    private static BigDecimal pow(BigDecimal base, double exponent) {
        return BigDecimal.valueOf(Math.pow(base.doubleValue(), exponent));
    }

    private static BigDecimal convertByMonth(EquivalentRateDTO rateDTO, BigDecimal base) {
        return pow(base, rateDTO.periodsPerMonth())
                .subtract(BigDecimal.ONE)
                .multiply(BigDecimal.valueOf(100))
                .setScale(2, RoundingMode.HALF_UP);
    }

    private static BigDecimal convertByYear(EquivalentRateDTO rateDTO, BigDecimal base) {
        return pow(base, rateDTO.periodsPerMonth() * 12)
                .subtract(BigDecimal.ONE)
                .multiply(BigDecimal.valueOf(100))
                .setScale(2, RoundingMode.HALF_UP);
    }

    private static BigDecimal convertByDay(EquivalentRateDTO rateDTO, BigDecimal base) {
        double adjustedPeriods = rateDTO.periodsPerMonth() * 0.3; // ou fórmula correta
        return pow(base, adjustedPeriods)
                .subtract(BigDecimal.ONE)
                .multiply(BigDecimal.valueOf(100))
                .setScale(2, RoundingMode.HALF_UP);
    }



}
