package com.kareemeldeen.Spring_Boot_Demo.engineers;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ControlEngineer implements Engineer{

    @Override
    public String getJob(){
        return "Responsible for managing a factory, creating a software for its machine, maintain its hardware part!";
    }
}
