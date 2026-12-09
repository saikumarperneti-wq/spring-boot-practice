package com.codingshuttle.spring_boot_practice.excercises.module4.service.impl;

import com.codingshuttle.spring_boot_practice.excercises.module4.dto.ConvertCurrencyResponse;
import com.codingshuttle.spring_boot_practice.excercises.module4.service.CurrencyConverterService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.math.RoundingMode;

//@Service
public class CurrencyConverterServiceImpl implements CurrencyConverterService {

    private final RestClient restClient;

    public CurrencyConverterServiceImpl(@Qualifier("currencyConverterRestClient") RestClient restClient){
        this.restClient = restClient;
    }

    @Override
    public BigDecimal getConvertedCurrency(String fromCurrency, String toCurrency, Long units) {

        ConvertCurrencyResponse response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/latest")
                        .queryParam("base_currency", fromCurrency)
                        .queryParam("currencies", toCurrency)
                        .build())
                .retrieve()
                .body(ConvertCurrencyResponse.class);

        if (response == null || response.getData() == null) {
            throw new RuntimeException("Unable to retrieve exchange rates");        }

        BigDecimal exchangeRate = response.getData().get(toCurrency.toUpperCase());

        if(exchangeRate == null ){
            throw new RuntimeException("Exchange rate not found");
        }

        return exchangeRate
                .multiply(BigDecimal.valueOf(units))
                .setScale(2, RoundingMode.HALF_UP);

    }
}
