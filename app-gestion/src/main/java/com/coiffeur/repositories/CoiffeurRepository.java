package com.coiffeur.repositories;

import com.coiffeur.entities.Coiffeur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoiffeurRepository extends JpaRepository<Coiffeur, Long> {}
