package com.me.financas.service;

import com.me.financas.dto.EquivalentRateDTO;
import com.me.financas.dto.NominalRateDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class RateService {

    public NominalRateDTO convertEquivalentToNominal(EquivalentRateDTO rateDTO) {
        BigDecimal base = BigDecimal.ONE.add(rateDTO.equivalentRate());
        BigDecimal nominalRate = base.pow(rateDTO.periodsPerYear())
                .subtract(BigDecimal.ONE)
                .multiply(BigDecimal.valueOf(100))
                .setScale(2, RoundingMode.HALF_UP); // até 4 casas decimais

        return new NominalRateDTO(nominalRate);
    }


}
