package com.example.module1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1Application implements CommandLineRunner {

    @Autowired
    CakeBaker cakeBaker;
	public static void main(String[] args) {
		SpringApplication.run(Module1Application.class, args);

//        CakeBaker cakeBaker=new CakeBaker();
//        cakeBaker.bakeCake();

    }

    @Override
    public void run(String... args) throws Exception {
        cakeBaker.bakeCake();
    }
}
