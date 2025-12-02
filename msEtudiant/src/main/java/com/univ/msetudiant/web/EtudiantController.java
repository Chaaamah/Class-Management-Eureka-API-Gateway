package com.univ.msetudiant.web;

import com.univ.msetudiant.dto.EtudiantReqDto;
import com.univ.msetudiant.dto.EtudiantResDto;
import com.univ.msetudiant.entities.Etudiant;
import com.univ.msetudiant.mappers.EtudiantMapper;
import com.univ.msetudiant.services.EtudiantService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiant")
public class EtudiantController {
    final EtudiantService etudiantService;
    final EtudiantMapper mapper;

    public EtudiantController(EtudiantService etudiantService, EtudiantMapper mapper) {
        this.etudiantService = etudiantService;
        this.mapper = mapper;
    }


    @GetMapping("/{id}")
    public EtudiantResDto findById(@PathVariable Long id) {
        return etudiantService.getEtudiantById(id);
    }

    @PostMapping("/add")
    public EtudiantResDto add(@RequestBody EtudiantReqDto etudiant) {
        return etudiantService.addEtudiant(etudiant);
    }

    @GetMapping("/filiere/{idFiliere}")
    public List<Etudiant> getStudentsByFiliere(@PathVariable Long idFiliere) {
        return etudiantService.getEtudiantsByIdFiliere(idFiliere);
    }
}
