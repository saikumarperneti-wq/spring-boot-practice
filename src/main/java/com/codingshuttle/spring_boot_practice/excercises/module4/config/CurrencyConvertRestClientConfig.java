package com.codingshuttle.spring_boot_practice.excercises.module4.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import static org.springframework.http.HttpHeaders.CONTENT_TYPE;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

//@Configuration
public class CurrencyConvertRestClientConfig {

    @Value("${currency-converter-client.base.url}")
    private String CURRENCY_CONVERTER_BASE_URL;

    @Value("${currency-converter-client.api-key}")
    private String API_KEY;

    @Bean("currencyConverterRestClient")
    RestClient getCurrencyConverterRestClient(){
        return RestClient.builder()
                .baseUrl(CURRENCY_CONVERTER_BASE_URL)
                .defaultHeader(CONTENT_TYPE, APPLICATION_JSON_VALUE)
                .defaultHeader("apikey", API_KEY)
                .build();
    }
}
