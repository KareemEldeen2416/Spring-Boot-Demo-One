package com.kareemeldeen.Spring_Boot_Demo.engineers;


import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
//@Lazy
public class SoftwareEngineer implements Engineer{

    public SoftwareEngineer(){
        System.out.println("Software Engineer bean has been scanned, and instantiated!");
    }

    @Override
    public String getJob(){
        return "Creating software solutions including backend, and frontend technology stacks!";
    }
}
