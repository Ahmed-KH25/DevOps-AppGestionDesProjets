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
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock IEquipeService equipeService;
    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new EquipeController(equipeService)).build();
    }

    @Test
    @DisplayName("POST /equipe/add renvoie l'équipe créée")
    void add() throws Exception {
        when(equipeService.addEquipe(any(Equipe.class))).thenReturn(Equipe.builder().id(1L).nom("Dev").build());
        mvc.perform(post("/equipe/add").contentType(MediaType.APPLICATION_JSON).content("{\"nom\":\"Dev\",\"specialite\":\"Java\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Dev"));
    }

    @Test
    @DisplayName("PUT /equipe/update renvoie l'équipe modifiée")
    void update() throws Exception {
        when(equipeService.updateEquipe(any(Equipe.class))).thenReturn(Equipe.builder().id(1L).nom("Ops").build());
        mvc.perform(put("/equipe/update").contentType(MediaType.APPLICATION_JSON).content("{\"id\":1,\"nom\":\"Ops\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Ops"));
    }

    @Test
    @DisplayName("GET /equipe/get/1 renvoie l'équipe")
    void getById() throws Exception {
        when(equipeService.getEquipeById(1L)).thenReturn(Equipe.builder().id(1L).nom("Dev").build());
        mvc.perform(get("/equipe/get/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @DisplayName("GET /equipe/all renvoie la liste")
    void all() throws Exception {
        when(equipeService.getAllEquipes()).thenReturn(List.of(new Equipe(), new Equipe()));
        mvc.perform(get("/equipe/all")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("DELETE /equipe/delete/1 appelle le service")
    void deleteById() throws Exception {
        mvc.perform(delete("/equipe/delete/1")).andExpect(status().isOk());
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    @DisplayName("GET /equipe/by-entreprise/5 renvoie les équipes de l'entreprise")
    void byEntreprise() throws Exception {
        when(equipeService.getEquipesByEntreprise(5L)).thenReturn(List.of(new Equipe()));
        mvc.perform(get("/equipe/by-entreprise/5")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    @DisplayName("PUT /equipe/assign-entreprise/1/2 affecte l'équipe à l'entreprise")
    void assignEntreprise() throws Exception {
        when(equipeService.assignEquipeToEntreprise(1L, 2L)).thenReturn(Equipe.builder().id(1L).build());
        mvc.perform(put("/equipe/assign-entreprise/1/2")).andExpect(status().isOk());
        verify(equipeService).assignEquipeToEntreprise(1L, 2L);
    }

    @Test
    @DisplayName("PUT /equipe/assign-projet/1/3 affecte l'équipe au projet")
    void assignProjet() throws Exception {
        when(equipeService.assignEquipeToProjet(1L, 3L)).thenReturn(Equipe.builder().id(1L).build());
        mvc.perform(put("/equipe/assign-projet/1/3")).andExpect(status().isOk());
        verify(equipeService).assignEquipeToProjet(1L, 3L);
    }
}
