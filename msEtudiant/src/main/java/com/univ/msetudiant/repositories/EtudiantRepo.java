package com.univ.msetudiant.repositories;

import com.univ.msetudiant.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EtudiantRepo extends JpaRepository<Etudiant, Long> {

    List<Etudiant> findAllByFiliereId(Long idFiliere);

}
