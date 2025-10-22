package com.nour.poste;

import com.nour.poste.entities.Poste;
import com.nour.poste.repos.PosteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@EnableFeignClients
@SpringBootApplication
public class PosteApplication {

	public static void main(String[] args) {
		SpringApplication.run(PosteApplication.class, args);
	}


    @Bean
    CommandLineRunner commandLineRunner(PosteRepository posteRepository) {
        return args -> {
            posteRepository.save(Poste.builder()
                    .name("Ressource Humaine")
                    .empCode("123")
                    .build());

        };
    }



    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }
}
