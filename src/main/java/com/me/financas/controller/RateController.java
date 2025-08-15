package com.me.financas.controller;

import com.me.financas.dto.EquivalentRateDTO;
import com.me.financas.dto.NominalRateDTO;
import com.me.financas.service.RateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rates")
@CrossOrigin(origins = "http://localhost:5173")
public class RateController {
    private final RateService service;

    public RateController(RateService service) {
        this.service = service;
    }

    @PostMapping("/convert/equivalent-to-nominal")
    public ResponseEntity<NominalRateDTO> converter(@RequestBody EquivalentRateDTO request){
        var result = service.convertEquivalentToNominal(request);

        return ResponseEntity.ok(result);
    }
}
