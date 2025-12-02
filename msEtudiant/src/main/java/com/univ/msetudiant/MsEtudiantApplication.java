 package com.univ.msetudiant;

import com.univ.msetudiant.dto.EtudiantReqDto;
import com.univ.msetudiant.dto.EtudiantResDto;
import com.univ.msetudiant.mappers.EtudiantMapper;
import com.univ.msetudiant.repositories.EtudiantRepo;
import com.univ.msetudiant.services.EtudiantService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

import java.sql.Date;
import java.time.LocalDate;

 @SpringBootApplication
public class MsEtudiantApplication {

     @Bean
     WebClient webClient() {
         return WebClient.builder().build();
     }
    public static void main(String[] args) {
        SpringApplication.run(MsEtudiantApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(EtudiantRepo etudiantRepo, EtudiantMapper etudiantMapper, EtudiantService etudiantService) {
        return args -> {
            EtudiantReqDto etudiantReqDto = EtudiantReqDto.builder()
                    .filiereId(1L)
                    .nom("Sam")
                    .email("sam@gmail.com")
                    .dateNaissance(LocalDate.of(2000, 12, 27))
                    .telephone("21293949392")
                    .prenom("Sami")
                    .build();
            etudiantRepo.save(etudiantMapper.toEntity(etudiantReqDto));

            //---------------------Test-----------------
            EtudiantResDto etudiant= etudiantService.getEtudiantById(1L);
            System.out.println(etudiant);

        };

    }
}
