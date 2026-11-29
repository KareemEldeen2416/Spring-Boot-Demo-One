package com.kareemeldeen.Spring_Boot_Demo.engineers;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
//@Lazy
public class ControlEngineer implements Engineer{


    public ControlEngineer(){
        System.out.println("Control Engineer bean has been scanned, and instantiated!");
    }

    @Override
    public String getJob(){
        return "Responsible for managing a factory, creating a software for its machine, maintain its hardware part!";
    }
}
