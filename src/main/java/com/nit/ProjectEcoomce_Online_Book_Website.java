package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;



@OpenAPIDefinition(
        info = @Info(
        title = "Ecommerc Book Store Management",
        version = "1.0",
        description = "Register Management App",
        contact = @Contact(name ="Gyanaranjan",email = "Gyana@gmail.com")))

@SpringBootApplication
@EnableCaching
public class ProjectEcoomce_Online_Book_Website {

	public static void main(String[] args) {
		SpringApplication.run(ProjectEcoomce_Online_Book_Website.class, args);
		System.out.println("hii welcome to my project");
	}

}
