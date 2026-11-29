package com.kareemeldeen.Spring_Boot_Demo.engineers;


import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
//@Lazy
public class CommunicationEngineer implements Engineer{

    public CommunicationEngineer(){
        System.out.println("Communication Engineer bean has been scanned, and instantiated");
    }

    @Override
    public String getJob() {
        return "Responsible for setting up networking assets!";
    }
}
