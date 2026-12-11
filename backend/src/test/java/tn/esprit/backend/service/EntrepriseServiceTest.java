package tn.esprit.backend.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceTest {

    @Mock EntrepriseRepository entrepriseRepository;
    @InjectMocks EntrepriseServiceImpl entrepriseService;

    @Test
    @DisplayName("Ajouter une entreprise")
    void addEntreprise() {
        Entreprise e = Entreprise.builder().nom("ESPRIT").adresse("Tunis").build();
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertEquals("ESPRIT", entrepriseService.addEntreprise(e).getNom());
    }

    @Test
    @DisplayName("Modifier une entreprise")
    void updateEntreprise() {
        Entreprise e = Entreprise.builder().id(1L).nom("Nouvelle").build();
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertEquals("Nouvelle", entrepriseService.updateEntreprise(e).getNom());
    }

    @Test
    @DisplayName("Consulter une entreprise existante")
    void getEntrepriseByIdFound() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(Entreprise.builder().id(1L).build()));
        assertEquals(1L, entrepriseService.getEntrepriseById(1L).getId());
    }

    @Test
    @DisplayName("Consulter une entreprise inexistante : retourne null")
    void getEntrepriseByIdNotFound() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    @DisplayName("Lister les entreprises")
    void getAllEntreprises() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(new Entreprise()));
        assertEquals(1, entrepriseService.getAllEntreprises().size());
    }

    @Test
    @DisplayName("Supprimer une entreprise")
    void deleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }
}
