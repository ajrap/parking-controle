package com.api.parkingcontrole;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ParkingControleApplication {

	public static void main(String[] args) {
		SpringApplication.run(ParkingControleApplication.class, args);
		System.out.println("Esse print com está no void main da aplicação para gerar os encodes da senha");
		System.out.println("Com a finalidade de pegar essa senha e persistir direto no banco, já que ainda nao foi feito o endpoint de cadastro");
		System.out.println(new BCryptPasswordEncoder().encode("senha123"));
	}

	@GetMapping("/")
	public String index(){
		return "Olá Mundo!!";
	}

}
