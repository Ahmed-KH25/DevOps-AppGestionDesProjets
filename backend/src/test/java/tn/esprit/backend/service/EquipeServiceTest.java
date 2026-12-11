package tn.esprit.backend.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceTest {

    @Mock EquipeRepository equipeRepository;
    @Mock EntrepriseRepository entrepriseRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks EquipeServiceImpl equipeService;

    @Test
    @DisplayName("Ajouter une équipe")
    void addEquipe() {
        Equipe e = Equipe.builder().nom("Dev").specialite("Java").build();
        when(equipeRepository.save(e)).thenReturn(e);
        assertEquals("Dev", equipeService.addEquipe(e).getNom());
    }

    @Test
    @DisplayName("Modifier une équipe")
    void updateEquipe() {
        Equipe e = Equipe.builder().id(1L).nom("Ops").build();
        when(equipeRepository.save(e)).thenReturn(e);
        assertEquals("Ops", equipeService.updateEquipe(e).getNom());
    }

    @Test
    @DisplayName("Consulter une équipe existante")
    void getEquipeByIdFound() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(Equipe.builder().id(1L).build()));
        assertEquals(1L, equipeService.getEquipeById(1L).getId());
    }

    @Test
    @DisplayName("Consulter une équipe inexistante : retourne null")
    void getEquipeByIdNotFound() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    @DisplayName("Lister les équipes")
    void getAllEquipes() {
        when(equipeRepository.findAll()).thenReturn(List.of(new Equipe(), new Equipe()));
        assertEquals(2, equipeService.getAllEquipes().size());
    }

    @Test
    @DisplayName("Supprimer une équipe")
    void deleteEquipe() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Lister les équipes d'une entreprise")
    void getEquipesByEntreprise() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(new Equipe()));
        assertEquals(1, equipeService.getEquipesByEntreprise(5L).size());
    }

    @Test
    @DisplayName("Affecter une équipe à une entreprise")
    void assignEquipeToEntreprise() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        Entreprise entreprise = Entreprise.builder().id(2L).nom("ESPRIT").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertEquals("ESPRIT", result.getEntreprise().getNom());
    }

    @Test
    @DisplayName("Affecter une équipe à un projet")
    void assignEquipeToProjet() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        Projet projet = Projet.builder().id(3L).sujet("Gestion").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 3L);

        assertEquals(1, result.getProjets().size());
        assertEquals("Gestion", result.getProjets().get(0).getSujet());
    }
}
