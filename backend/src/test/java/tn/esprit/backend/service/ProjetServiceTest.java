package tn.esprit.backend.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceTest {

    @Mock ProjetRepository projetRepository;
    @InjectMocks ProjetServiceImpl projetService;

    @Test
    @DisplayName("Ajouter un projet : le projet est enregistré")
    void addProjet() {
        Projet p = Projet.builder().sujet("Gestion").build();
        when(projetRepository.save(p)).thenReturn(p);
        assertEquals("Gestion", projetService.addProjet(p).getSujet());
        verify(projetRepository).save(p);
    }

    @Test
    @DisplayName("Modifier un projet : le projet est enregistré avec ses nouvelles valeurs")
    void updateProjet() {
        Projet p = Projet.builder().id(1L).sujet("Nouveau").build();
        when(projetRepository.save(p)).thenReturn(p);
        assertEquals("Nouveau", projetService.updateProjet(p).getSujet());
    }

    @Test
    @DisplayName("Consulter un projet existant")
    void getProjetByIdFound() {
        Projet p = Projet.builder().id(1L).sujet("Gestion").build();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));
        assertEquals(1L, projetService.getProjetById(1L).getId());
    }

    @Test
    @DisplayName("Consulter un projet inexistant : retourne null")
    void getProjetByIdNotFound() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(projetService.getProjetById(99L));
    }

    @Test
    @DisplayName("Lister les projets")
    void getAllProjets() {
        when(projetRepository.findAll()).thenReturn(List.of(new Projet(), new Projet()));
        assertEquals(2, projetService.getAllProjets().size());
    }

    @Test
    @DisplayName("Supprimer un projet")
    void deleteProjet() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }
}
