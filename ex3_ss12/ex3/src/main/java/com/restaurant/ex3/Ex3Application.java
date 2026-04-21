package com.restaurant.ex3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ex3Application {
    private HospitalComponent hospitalComponent;

    @Autowired
    public void setHospitalComponent(HospitalComponent hospitalComponent) {
        this.hospitalComponent = hospitalComponent;
        hospitalComponent.printInfor();
    }

    public static void main(String[] args) {
        SpringApplication.run(Ex3Application.class, args);
    }

}