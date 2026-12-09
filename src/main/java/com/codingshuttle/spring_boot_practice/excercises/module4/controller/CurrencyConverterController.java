package com.codingshuttle.spring_boot_practice.excercises.module4.controller;

import com.codingshuttle.spring_boot_practice.excercises.module4.service.CurrencyConverterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/currency-converter")
@RequiredArgsConstructor
public class CurrencyConverterController {

    /*private final CurrencyConverterService currencyConverterService;

    @GetMapping("/convertCurrency")
    public ResponseEntity<BigDecimal> convertCurrency(@RequestParam String fromCurrency,
                                                      @RequestParam String toCurrency,
                                                      @RequestParam Long units){
        return ResponseEntity.ok(currencyConverterService.getConvertedCurrency(fromCurrency, toCurrency, units));
    }*/

}
