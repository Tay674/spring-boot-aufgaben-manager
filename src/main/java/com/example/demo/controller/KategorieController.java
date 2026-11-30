package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Kategorie;
import com.example.demo.repository.KategorieRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/kategorien")
@Tag(name = "Kategorien", description = "Verwaltung und Suche von Kategorien")
public class KategorieController {
	
	
	private final KategorieRepository kategorieRepository;

	public KategorieController(KategorieRepository kategorieRepository) {
		this.kategorieRepository = kategorieRepository; 
	}

	@Operation(summary = "Alle Kategorien abrufen", description = "Gibt die Liste aller verfügbaren Aufgaben-Kategorien zurück.")
	@GetMapping()
	public List<Kategorie> alleKategorien() {
		return kategorieRepository.findAll();
	}
	
	@PostMapping()
	public Kategorie saveKategorie(@Valid @RequestBody Kategorie kategorie){
		return kategorieRepository.save(kategorie);
	}
}
