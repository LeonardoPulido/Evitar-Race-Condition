package com.example.demo;

import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

//Aplicacion de instancia de Spring Boot
	public static void main(String[] args) {
		//Se crea la instancia de la aplicacion
		SpringApplication app = new SpringApplication(DemoApplication.class);

		//Ahora modificamos la configuracion antes de arrancar
		//Aqui desactivamos el banner.
		app.setBannerMode(Banner.Mode.OFF);

		//Arrancamos la aplicacion
		app.run(args);
	}

}
