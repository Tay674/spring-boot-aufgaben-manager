package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.KategorieRequest;
import com.example.demo.dto.KategorieResponse;
import com.example.demo.service.KategorieService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/kategorien")
@Tag(name = "Kategorien", description = "Verwaltung und Suche von Kategorien")
public class KategorieController {
	
	
	private final KategorieService kategorieService;

	public KategorieController(KategorieService kategorieService) {
		this.kategorieService = kategorieService; 
	}

	@Operation(summary = "Alle Kategorien abrufen", description = "Gibt die Liste aller verfügbaren Aufgaben-Kategorien zurück.")
	@GetMapping()
	public List<KategorieResponse> alleKategorien() {
		return kategorieService.alleKategorien();
	}
	
	@PostMapping()
	@ResponseStatus(HttpStatus.CREATED)
	public KategorieResponse saveKategorie(@Valid @RequestBody KategorieRequest kategorie){
		return kategorieService.neueKategorie(kategorie);
	}
	
	
	@Operation(summary = "Kategorie löschen", description = "Löscht eine eigene Kategorie und entfernt die Zuordnung bei betroffenen Aufgaben.")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteKategorie(@PathVariable int id){
		if(kategorieService.deleteKategorie(id)) {
			return ResponseEntity.noContent().build();
		}
		
		return ResponseEntity.notFound().build();
	}
	
}
