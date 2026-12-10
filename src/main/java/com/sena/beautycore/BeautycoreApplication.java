package com.sena.beautycore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BeautycoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(BeautycoreApplication.class, args);

		System.out.println("\n========================================");
        System.out.println("       BEAUTYCORE INICIADO");
        System.out.println("========================================");
        System.out.println(" Swagger UI:");
        System.out.println(" http://localhost:8080/swagger-ui/index.html");
        System.out.println("----------------------------------------");
	}

}
