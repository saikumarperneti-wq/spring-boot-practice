package com.codingshuttle.spring_boot_practice.excercises.module4.service;

import java.math.BigDecimal;

public interface CurrencyConverterService {
    BigDecimal getConvertedCurrency(String fromCurrency, String toCurrency, Long units);
}
