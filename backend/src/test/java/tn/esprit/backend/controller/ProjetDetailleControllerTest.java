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
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock IProjetDetailleService projetDetailleService;
    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new ProjetDetailleController(projetDetailleService)).build();
    }

    @Test
    @DisplayName("POST /projet-detaille/add renvoie le projet détaillé créé")
    void add() throws Exception {
        when(projetDetailleService.addProjetDetaille(any(ProjetDetaille.class)))
                .thenReturn(ProjetDetaille.builder().id(1L).technologie("Spring").build());
        mvc.perform(post("/projet-detaille/add").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"description\":\"API\",\"technologie\":\"Spring\",\"coutProvisoire\":1000.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.technologie").value("Spring"));
    }

    @Test
    @DisplayName("PUT /projet-detaille/update renvoie le projet détaillé modifié")
    void update() throws Exception {
        when(projetDetailleService.updateProjetDetaille(any(ProjetDetaille.class)))
                .thenReturn(ProjetDetaille.builder().id(1L).description("Maj").build());
        mvc.perform(put("/projet-detaille/update").contentType(MediaType.APPLICATION_JSON).content("{\"id\":1,\"description\":\"Maj\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Maj"));
    }

    @Test
    @DisplayName("GET /projet-detaille/get/1 renvoie le projet détaillé")
    void getById() throws Exception {
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(ProjetDetaille.builder().id(1L).build());
        mvc.perform(get("/projet-detaille/get/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @DisplayName("GET /projet-detaille/all renvoie la liste")
    void all() throws Exception {
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(new ProjetDetaille()));
        mvc.perform(get("/projet-detaille/all")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    @DisplayName("DELETE /projet-detaille/delete/1 appelle le service")
    void deleteById() throws Exception {
        mvc.perform(delete("/projet-detaille/delete/1")).andExpect(status().isOk());
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    @DisplayName("GET /projet-detaille/by-projet/4 renvoie les projets détaillés du projet")
    void byProjet() throws Exception {
        when(projetDetailleService.getProjetDetaillesByProjet(4L)).thenReturn(List.of(new ProjetDetaille(), new ProjetDetaille()));
        mvc.perform(get("/projet-detaille/by-projet/4")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("PUT /projet-detaille/assign-projet/1/4 affecte le projet détaillé au projet")
    void assign() throws Exception {
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 4L)).thenReturn(ProjetDetaille.builder().id(1L).build());
        mvc.perform(put("/projet-detaille/assign-projet/1/4")).andExpect(status().isOk());
        verify(projetDetailleService).assignProjetDetailleToProjet(1L, 4L);
    }
}
