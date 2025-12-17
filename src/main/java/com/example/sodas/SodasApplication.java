package com.example.sodas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class SodasApplication {

	public static void main(String[] args) {
		SpringApplication.run(SodasApplication.class, args);
	}

}

@RestController
class SodaController {

    @Value("${app.environment:development}")
    private String environment;

    @GetMapping("/sodas")
    public List<String> getSodas() {
        List<String> sodas = new ArrayList<>(Arrays.asList("Coca-Cola", "Pepsi", "Dr. Pepper", "Sprite"));
        
        if (!"production".equalsIgnoreCase(environment)) {
            return sodas.stream()
				.filter(s -> !s.equals("Coca-Cola"))
				.collect(Collectors.toList());
        }
        return sodas;
    }
}
