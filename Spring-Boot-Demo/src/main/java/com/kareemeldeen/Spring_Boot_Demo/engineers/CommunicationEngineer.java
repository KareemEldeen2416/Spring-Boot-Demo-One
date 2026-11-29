package com.kareemeldeen.Spring_Boot_Demo.engineers;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
//@Lazy
public class CommunicationEngineer implements Engineer{

    public CommunicationEngineer(){
        System.out.println("Communication Engineer bean has been scanned, and instantiated");
    }

    @PostConstruct
    public void prepare(){
        System.out.println("Communication Engineer has got his needed wires!");
    }

    @PreDestroy
    public void getNormal(){
        System.out.println("He has been a human again ;)");
    }

    @Override
    public String getJob() {
        return "Responsible for setting up networking assets!";
    }
}
