package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Benutzer;
import com.example.demo.model.Kategorie;

public interface KategorieRepository extends JpaRepository<Kategorie, Integer>{

	List<Kategorie> findByBenutzer(Benutzer benutzer);
	
	Optional<Kategorie> findByIdAndBenutzer(int id , Benutzer benutzer);
	
	boolean existsByNameIgnoreCaseAndBenutzer(String name,Benutzer benutzer);
	
}
