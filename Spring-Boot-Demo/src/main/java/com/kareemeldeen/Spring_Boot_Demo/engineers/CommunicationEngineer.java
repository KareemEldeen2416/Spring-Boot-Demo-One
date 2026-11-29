package com.kareemeldeen.Spring_Boot_Demo.engineers;


import org.springframework.stereotype.Component;

@Component
public class CommunicationEngineer implements Engineer{
    @Override
    public String getJob() {
        return "Responsible for setting up networking assets!";
    }
}
