package com.codingshuttle.spring_boot_practice.module_1_excercise.impl;

import com.codingshuttle.spring_boot_practice.module_1_excercise.Frosting;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("chocolateFrosting")
public class ChocolateFrosting implements Frosting {

    @Override
    public String getFrostingType() {
        return "Chocolate Frosting";
    }
}
