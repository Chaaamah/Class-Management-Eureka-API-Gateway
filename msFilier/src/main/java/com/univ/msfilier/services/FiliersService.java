package com.univ.msfilier.services;

import com.univ.msfilier.dto.EtudiantsDeFiliereDTO;
import com.univ.msfilier.dto.FiliereReq;
import com.univ.msfilier.dto.FiliereResp;

public interface FiliersService {
    FiliereResp addFiliere(FiliereReq filiere);
    FiliereResp findFiliere(Long filiereId);
    EtudiantsDeFiliereDTO etudiantsDeFiliere(Long filiereId);

}
