package com.kareemeldeen.Spring_Boot_Demo.configuration;


import com.kareemeldeen.Spring_Boot_Demo.engineers.Engineer;
import com.kareemeldeen.Spring_Boot_Demo.engineers.MedicalEngineer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EngineerConfig {


    @Bean("medicalEngineer")
    public Engineer medicalEngineer(){
        return new MedicalEngineer();
    }

}
