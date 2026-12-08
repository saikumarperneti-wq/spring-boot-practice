package com.codingshuttle.spring_boot_practice.excercises.module4.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConvertCurrencyResponse {

    private Map<String, BigDecimal> data;
}
