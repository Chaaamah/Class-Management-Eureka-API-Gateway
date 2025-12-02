package com.univ.msetudiant.services;

import com.univ.msetudiant.dto.EtudiantReqDto;
import com.univ.msetudiant.dto.EtudiantResDto;
import com.univ.msetudiant.entities.Etudiant;

import java.util.List;

public interface EtudiantService {
    EtudiantResDto getEtudiantById(Long id);
    EtudiantResDto addEtudiant(EtudiantReqDto etudiantReqDto);
    List<Etudiant> getEtudiantsByIdFiliere(Long idFiliere);
}
