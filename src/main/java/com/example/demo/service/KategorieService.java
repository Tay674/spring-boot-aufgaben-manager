package com.example.demo.service;


import java.util.List;
import java.util.Optional;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.KategorieRequest;
import com.example.demo.dto.KategorieResponse;
import com.example.demo.model.Aufgabe;
import com.example.demo.model.Benutzer;
import com.example.demo.model.Kategorie;
import com.example.demo.repository.AufgabenRepository;
import com.example.demo.repository.BenutzerRepository;
import com.example.demo.repository.KategorieRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class KategorieService {

	
	

	private final AufgabenRepository aufgabenRepository;
	private final BenutzerRepository benutzerRepository;
	private final KategorieRepository kategorieRepositroy ;
	
	

	public KategorieService(AufgabenRepository aufgabenRepository,BenutzerRepository benutzerRepository, KategorieRepository kategorieRepository ) {
		this.aufgabenRepository = aufgabenRepository;
		this.benutzerRepository = benutzerRepository;
		this.kategorieRepositroy = kategorieRepository;
	}
	
	
	
	public List<KategorieResponse> alleKategorien(){
		return kategorieRepositroy.findAll().stream().map(this::toResponse).toList();
		
	}
	
	public KategorieResponse neueKategorie(KategorieRequest request) {
	Benutzer benutzer = aktuellerBenutzer();
	if(kategorieRepositroy.existsByNameIgnoreCaseAndBenutzer(request.name(), benutzer))  {
		throw new IllegalArgumentException("Kategorie existiert bereits");
	}
	
	Kategorie neueKategorie = new Kategorie(request.name().trim());
	neueKategorie.setBenutzer(benutzer);
	return toResponse(kategorieRepositroy.save(neueKategorie));
	
	}
	
	@Transactional 
	public boolean deleteKategorie(int id) {
		Optional<Kategorie> katOpt = kategorieRepositroy.findByIdAndBenutzer(id, aktuellerBenutzer());
		if (katOpt.isPresent()) {
		    Kategorie kat = katOpt.get();
		    List<Aufgabe> aufgaben = aufgabenRepository.findByKategorie(kat);
		    aufgaben.forEach(a->a.setKategorie(null));
			kategorieRepositroy.delete(kat);
		}
		
		return true;
	
	}
	
	
	private KategorieResponse toResponse(Kategorie k) {
		return new KategorieResponse(k.getId(),k.getName());
	}
	
	private Benutzer aktuellerBenutzer() {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Benutzer benutzer  = benutzerRepository.findByUsername(username).orElseThrow(() -> new EntityNotFoundException("Benutzer nicht gefunden"));
		return benutzer;
	}
	
	
	
}
