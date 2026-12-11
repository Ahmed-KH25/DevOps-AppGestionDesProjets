package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock IProjetService projetService;
    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new ProjetController(projetService)).build();
    }

    @Test
    @DisplayName("POST /projet/add renvoie le projet créé")
    void add() throws Exception {
        when(projetService.addProjet(any(Projet.class))).thenReturn(Projet.builder().id(1L).sujet("Gestion").build());
        mvc.perform(post("/projet/add").contentType(MediaType.APPLICATION_JSON).content("{\"sujet\":\"Gestion\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.sujet").value("Gestion"));
    }

    @Test
    @DisplayName("PUT /projet/update renvoie le projet modifié")
    void update() throws Exception {
        when(projetService.updateProjet(any(Projet.class))).thenReturn(Projet.builder().id(1L).sujet("Maj").build());
        mvc.perform(put("/projet/update").contentType(MediaType.APPLICATION_JSON).content("{\"id\":1,\"sujet\":\"Maj\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sujet").value("Maj"));
    }

    @Test
    @DisplayName("GET /projet/get/1 renvoie le projet")
    void getById() throws Exception {
        when(projetService.getProjetById(1L)).thenReturn(Projet.builder().id(1L).sujet("Gestion").build());
        mvc.perform(get("/projet/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sujet").value("Gestion"));
    }

    @Test
    @DisplayName("GET /projet/all renvoie la liste des projets")
    void all() throws Exception {
        when(projetService.getAllProjets()).thenReturn(List.of(new Projet(), new Projet()));
        mvc.perform(get("/projet/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("DELETE /projet/delete/1 appelle le service")
    void deleteById() throws Exception {
        mvc.perform(delete("/projet/delete/1")).andExpect(status().isOk());
        verify(projetService).deleteProjet(1L);
    }
}
