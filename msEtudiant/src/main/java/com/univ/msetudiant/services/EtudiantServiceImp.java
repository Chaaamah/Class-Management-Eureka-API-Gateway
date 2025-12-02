package com.univ.msetudiant.services;

import com.univ.msetudiant.dto.EtudiantReqDto;
import com.univ.msetudiant.dto.EtudiantResDto;
import com.univ.msetudiant.dto.FiliereDto;
import com.univ.msetudiant.entities.Etudiant;
import com.univ.msetudiant.mappers.EtudiantMapper;
import com.univ.msetudiant.repositories.EtudiantRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Optional;

@Service
public class EtudiantServiceImp implements EtudiantService{

    final EtudiantRepo repo;
    final EtudiantMapper mapper;
    final EtudiantRepo etudiantRepo;
    final WebClient webClient;

    public EtudiantServiceImp(EtudiantRepo repo, EtudiantMapper mapper, EtudiantRepo etudiantRepo, WebClient webClient) {
        this.repo = repo;
        this.mapper = mapper;
        this.etudiantRepo = etudiantRepo;
        this.webClient = webClient;
    }

    @Override
    public EtudiantResDto getEtudiantById(Long id) {
        Optional<Etudiant> etudiant = repo.findById(id);
        if(etudiant.isPresent()){
            Etudiant etudiant1 = etudiant.get();
            EtudiantResDto etudiantResDto = mapper.toDto(etudiant1);
            //--------------Filiere------------
            FiliereDto filiereDto = webClient.get()
                    .uri("http://localhost:8080/api/filiere/"+etudiant1.getFiliereId())
                    .retrieve()
                    .bodyToMono(FiliereDto.class)
                    .block();
            //---------------------------------
            etudiantResDto.setFiliere(filiereDto);
            return etudiantResDto;

            //return mapper.toDto(etudiant1);
        }else{
            throw new EntityNotFoundException("Etudiant not found");
        }
    }



    @Override
    public EtudiantResDto addEtudiant(EtudiantReqDto etudiantReqDto) {
        return mapper.toDto(etudiantRepo.save(mapper.toEntity(etudiantReqDto)));
    }

    @Override
    public List<Etudiant> getEtudiantsByIdFiliere(Long idFiliere) {
        return etudiantRepo.findAllByFiliereId(idFiliere);
    }


}
