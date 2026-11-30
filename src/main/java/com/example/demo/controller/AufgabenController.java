package com.example.demo.controller;

import com.example.demo.dto.AufgabenResponse;
import com.example.demo.model.Prioritaet;
import com.example.demo.dto.AufgabenRequest;
import com.example.demo.service.AufgabenService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import java.util.List;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/aufgaben")
@Tag(name = "Aufgaben", description = "Verwaltung und Suche von Aufgaben")
public class AufgabenController {

	private final AufgabenService aufgabenService;

	public AufgabenController(AufgabenService aufgabenService) {
		this.aufgabenService = aufgabenService;
	}
	
	@Operation(summary = "Aufgaben suchen und filtern", description = "Liefert eine paginierte Liste der eigenen Aufgaben, optional gefiltert nach Titel, Status und Priorität.")
	@GetMapping()
	public Page<AufgabenResponse> getAufgaben(@RequestParam(required = false) String titel,@RequestParam(required = false) Boolean erledigt,@RequestParam(required = false) Prioritaet prioritaet,@PageableDefault(size = 10, sort = "id") @ParameterObject Pageable pageable) {
		
		return aufgabenService.sucheAufgaben(titel, erledigt, prioritaet, pageable);
	}
	
	
	
	@Operation(summary = "Neue Aufgabe erstellen", description = "Legt eine neue Aufgabe für den aktuell eingeloggten Benutzer an.")
	@PostMapping()
	public AufgabenResponse neueAufgabe(@Valid @RequestBody AufgabenRequest request){
		return aufgabenService.neueAufgabe(request);
	}

	@Operation(summary = "Aufgabe aktualisieren", description = "Aktualisiert Titel, Status, Kategorie, Priorität und Fälligkeitsdatum einer bestehenden eigenen Aufgabe.")
	@PutMapping("/{id}")
	public ResponseEntity<AufgabenResponse> updateAufgabe(@PathVariable int id,@Valid @RequestBody AufgabenRequest geaenderteAufgabe) {
		return aufgabenService.updateAufgabe(id, geaenderteAufgabe).map(aufgabe -> ResponseEntity.ok(aufgabe))
				.orElse(ResponseEntity.notFound().build());
	}

	@Operation(summary = "Aufgabe löschen", description = "Löscht eine eigene Aufgabe unwiderruflich anhand ihrer ID.")
	@DeleteMapping("/{id}")
	public ResponseEntity<AufgabenResponse> deleteAufgabe(@PathVariable int id) {
		if (aufgabenService.deleteAufgabe(id)) {
			return ResponseEntity.noContent().build();
		}

		return ResponseEntity.notFound().build();
	}

	@GetMapping("/filter")
	public List<AufgabenResponse> aufgabeFilter(@RequestParam boolean erledigt) {
		return aufgabenService.aufgabenNachStatus(erledigt);
	}
	
	@GetMapping("/prioritaet")
	public List<AufgabenResponse> prioritaetFilter(@RequestParam Prioritaet prioritaet){
		return aufgabenService.aufgabenNachPrioritaet(prioritaet);
		
	}
	
	
	

}
