package com.codingshuttle.spring_boot_practice.module_1_excercise.impl;

import com.codingshuttle.spring_boot_practice.module_1_excercise.Frosting;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("strawberryFrosting")
public class StrawberryFrosting implements Frosting {

    @Override
    public String getFrostingType() {
        return "Strawberry Frosting";
    }
}
