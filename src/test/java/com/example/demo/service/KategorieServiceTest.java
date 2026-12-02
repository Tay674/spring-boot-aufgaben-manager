package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import com.example.demo.dto.KategorieRequest;
import com.example.demo.dto.KategorieResponse;
import com.example.demo.model.Aufgabe;
import com.example.demo.model.Benutzer;
import com.example.demo.model.Kategorie;
import com.example.demo.repository.AufgabenRepository;
import com.example.demo.repository.BenutzerRepository;
import com.example.demo.repository.KategorieRepository;

@ExtendWith(MockitoExtension.class)
public class KategorieServiceTest {

    @Mock
    private KategorieRepository kategorieRepository;

    @Mock
    private AufgabenRepository aufgabenRepository;

    @Mock
    private BenutzerRepository benutzerRepository;

    @InjectMocks
    private KategorieService kategorieService;

    private Benutzer testBenutzer;

    @BeforeEach
    void setupSecurity() {
        testBenutzer = new Benutzer("testuser", "geheim123");
        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken("testuser", "geheim123")
        );
        lenient().when(benutzerRepository.findByUsername("testuser"))
            .thenReturn(Optional.of(testBenutzer));
    }

    @Test
    void neueKategorie_sollKategorieSpeichern_wennNameNochFreiIst() {
        KategorieRequest request = new KategorieRequest("Studium");
        when(kategorieRepository.existsByNameIgnoreCaseAndBenutzer("Studium", testBenutzer)).thenReturn(false);
        when(kategorieRepository.save(any(Kategorie.class))).thenAnswer(inv -> inv.getArgument(0));

        KategorieResponse response = kategorieService.neueKategorie(request);

        assertEquals("Studium", response.name());
        verify(kategorieRepository).save(any(Kategorie.class));
    }

    @Test
    void neueKategorie_sollExceptionWerfen_wennNameBereitsExistiert() {
        KategorieRequest request = new KategorieRequest("Arbeit");
        when(kategorieRepository.existsByNameIgnoreCaseAndBenutzer("Arbeit", testBenutzer)).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> kategorieService.neueKategorie(request));
        verify(kategorieRepository, never()).save(any());
    }

    @Test
    void deleteKategorie_sollAufgabenEntkoppelnUndKategorieLoeschen() {
        Kategorie kat = new Kategorie("Privat");
        Aufgabe aufgabe = new Aufgabe("Einkaufen", false,null);
        aufgabe.setKategorie(kat);

        when(kategorieRepository.findByIdAndBenutzer(1, testBenutzer)).thenReturn(Optional.of(kat));
        when(aufgabenRepository.findByKategorie(kat)).thenReturn(List.of(aufgabe));

        boolean geloescht = kategorieService.deleteKategorie(1);

        assertTrue(geloescht);
        assertNull(aufgabe.getKategorie());
        verify(kategorieRepository).delete(kat);
    }
}
