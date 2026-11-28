package com.kareemeldeen.Spring_Boot_Demo.engineers;


import org.springframework.stereotype.Component;

@Component
public class SoftwareEngineer implements Engineer{

    @Override
    public String getJob(){
        return "Creating software solutions including backend, and frontend technology stacks!";
    }
}
