package com.kareemeldeen.Spring_Boot_Demo.rest;


import com.kareemeldeen.Spring_Boot_Demo.engineers.Engineer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/engineers")
public class DemoRestController {

    private Engineer engineer;

    //-----Constructor Injection-----//
    /*
    @Autowired
    public DemoRestController(Engineer engineer) {
        this.engineer = engineer;
    }
    */


    //-----Setter Injection-----//
    @Autowired
    public void setEngineer(@Qualifier("communicationEngineer") Engineer engineer) {
        this.engineer = engineer;
    }

    @Value("${engineer.name}")
    private String engineerName;

    @Value("${engineer.department}")
    private String engineerDepartment;

    @GetMapping("/info")
    public String info(){
        return "Enginner "+engineerName+" works at "+engineerDepartment;
    }

    @GetMapping("/electronic-engineer")
    public String electronicEngineer(){
        return this.engineer.getJob();
    }
}
