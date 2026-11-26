package com.codingshuttle.spring_boot_practice.module_1_excercise.impl;

import com.codingshuttle.spring_boot_practice.module_1_excercise.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("strawberrySyrup")
public class StrawberrySyrup implements Syrup {
    @Override
    public String getSyrupType() {
        return "Strawberry Syrup";
    }
}
