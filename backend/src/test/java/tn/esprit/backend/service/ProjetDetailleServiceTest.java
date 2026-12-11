package tn.esprit.backend.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceTest {

    @Mock ProjetDetailleRepository projetDetailleRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks ProjetDetailleServiceImpl projetDetailleService;

    @Test
    @DisplayName("Ajouter un projet détaillé")
    void addProjetDetaille() {
        ProjetDetaille pd = ProjetDetaille.builder().description("API").technologie("Spring").coutProvisoire(1000.0).build();
        when(projetDetailleRepository.save(pd)).thenReturn(pd);
        assertEquals("Spring", projetDetailleService.addProjetDetaille(pd).getTechnologie());
    }

    @Test
    @DisplayName("Modifier un projet détaillé")
    void updateProjetDetaille() {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).description("Maj").build();
        when(projetDetailleRepository.save(pd)).thenReturn(pd);
        assertEquals("Maj", projetDetailleService.updateProjetDetaille(pd).getDescription());
    }

    @Test
    @DisplayName("Consulter un projet détaillé existant")
    void getByIdFound() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(ProjetDetaille.builder().id(1L).build()));
        assertEquals(1L, projetDetailleService.getProjetDetailleById(1L).getId());
    }

    @Test
    @DisplayName("Consulter un projet détaillé inexistant : retourne null")
    void getByIdNotFound() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(projetDetailleService.getProjetDetailleById(99L));
    }

    @Test
    @DisplayName("Lister les projets détaillés")
    void getAll() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    @DisplayName("Supprimer un projet détaillé")
    void delete() {
        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Lister les projets détaillés d'un projet")
    void getByProjet() {
        when(projetDetailleRepository.findByProjetId(4L)).thenReturn(List.of(new ProjetDetaille(), new ProjetDetaille()));
        assertEquals(2, projetDetailleService.getProjetDetaillesByProjet(4L).size());
    }

    @Test
    @DisplayName("Affecter un projet détaillé à un projet")
    void assignToProjet() {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).build();
        Projet projet = Projet.builder().id(4L).sujet("Gestion").build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(4L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        assertEquals("Gestion", projetDetailleService.assignProjetDetailleToProjet(1L, 4L).getProjet().getSujet());
    }
}
