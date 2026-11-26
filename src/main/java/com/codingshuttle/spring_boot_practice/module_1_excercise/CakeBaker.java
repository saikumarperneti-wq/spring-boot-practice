package com.codingshuttle.spring_boot_practice.module_1_excercise;

import com.codingshuttle.spring_boot_practice.module_1_excercise.impl.ChocolateFrosting;
import com.codingshuttle.spring_boot_practice.module_1_excercise.impl.StrawberryFrosting;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {

    private final Frosting frosting;
    private final Syrup syrup;

    public CakeBaker(@Qualifier("chocolateFrosting") Frosting frosting,
                     @Qualifier("strawberrySyrup") Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    @PostConstruct
    void preparationStart(){
        System.out.println("Cake Preparation Started....");
    }

    public void bakeCake(){
        System.out.println("Preparing the cake now...");

        System.out.println("Applying Frosting now... Frosting Type: "+ frosting.getFrostingType());
        System.out.println("Adding Syrup now... Syrup Type: "+ syrup.getSyrupType());

        System.out.println("Your cake is ready");
    }

    @PreDestroy
    void cakeBakerClosed(){
        System.out.println("Cake Baker Closed....");
    }
}
