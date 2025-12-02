package com.univ.msfilier;

import com.univ.msfilier.dto.FiliereReq;
import com.univ.msfilier.dto.FiliereResp;
import com.univ.msfilier.entities.Cycle;
import com.univ.msfilier.entities.Filiere;
import com.univ.msfilier.mappers.FiliereMapper;
import com.univ.msfilier.repositories.FiliereRepo;
import io.netty.resolver.DefaultAddressResolverGroup;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.util.Optional;

@SpringBootApplication
public class MsFilierApplication {

    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        HttpClient httpClient = HttpClient.create().resolver(DefaultAddressResolverGroup.INSTANCE);
        return WebClient.builder()
                .clientConnector(new ReactorClientHttpConnector(httpClient));
    }
    @Bean
    public WebClient webClient(WebClient.Builder webClientBuilder) {
        return webClientBuilder.build();   }

    public static void main(String[] args) {
        SpringApplication.run(MsFilierApplication.class, args);
    }
//-------------
    @Bean
    CommandLineRunner commandLineRunner(FiliereRepo filiereRepo, FiliereMapper filiereMapper) {
        return args -> {
            /*Filiere f1 = Filiere.builder()
                    .cycle(Cycle.DOCTORAT)
                    .titre("SC Ing")
                    .build();
            filiereRepo.save(f1);*/
            FiliereReq filiereReq = FiliereReq.builder()
                    .titre("G Indus")
                    .cycle(Cycle.INGENIERIE)
                    .build();
            filiereRepo.save(filiereMapper.toEntity(filiereReq));
            Optional<Filiere> filiere = filiereRepo.findById(1L);
            if (filiere.isPresent()) {
                FiliereResp filiereResp = filiereMapper.toResp(filiere.get());
                System.out.println(filiereResp);
            }else {
                throw new EntityNotFoundException("not found");
            }


        };
    }
}
