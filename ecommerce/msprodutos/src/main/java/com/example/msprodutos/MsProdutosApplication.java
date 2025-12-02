package com.example.msprodutos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MsProdutosApplication {

	public static void main(String[] args) {
		System.out.println("--- INICIANDO DEBUG DE VARIAVEIS DE AMBIENTE ---");
		System.out.println("Lendo SPRING_DATASOURCE_URL: " + System.getenv("SPRING_DATASOURCE_URL"));
		System.out.println("Lendo SPRING_DATASOURCE_USERNAME: " + System.getenv("SPRING_DATASOURCE_USERNAME"));
		System.out.println("Lendo SPRING_DATASOURCE_PASSWORD: " + (System.getenv("SPRING_DATASOURCE_PASSWORD") != null ? "[DEFINIDO]" : "null"));
		System.out.println("--- FIM DO DEBUG ---");

		SpringApplication.run(MsProdutosApplication.class, args);
	}

}
