package com.univ.msfilier.web;

import com.univ.msfilier.dto.EtudiantsDeFiliereDTO;
import com.univ.msfilier.dto.FiliereResp;
import com.univ.msfilier.services.FiliersService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/filiere")
public class FiliereController {
    private FiliersService filieresService;
    public FiliereController(FiliersService filieresService) {
        this.filieresService = filieresService;
    }

    @GetMapping("/{id}")
    FiliereResp getFiliere(@PathVariable Long id) {
        return filieresService.findFiliere(id);
    }

    @GetMapping("/etudiants/{idFiliere}")
    EtudiantsDeFiliereDTO getEtudiantsDeFiliere(@PathVariable Long idFiliere) {
        return filieresService.etudiantsDeFiliere(idFiliere);
    }
}
