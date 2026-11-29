package com.kareemeldeen.Spring_Boot_Demo.engineers;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class MedicalEngineer implements Engineer{
    @Override
    public String getJob() {
        return "Responsible for medical devices implementation";
    }

    @PostConstruct
    public void getDesign(){
        System.out.println("Medical device design has been gained!");
    }

    @PreDestroy
    public void createdDevice(){
        System.out.println("Medical device has been created as required ;)");
    }

    public MedicalEngineer(){
        System.out.println("Medical Engineer has been scanned by configuration file, and instantiated!");
    }
}
