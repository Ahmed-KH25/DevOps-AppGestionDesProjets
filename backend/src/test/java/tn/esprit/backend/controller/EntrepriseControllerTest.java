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
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock IEntrepriseService entrepriseService;
    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new EntrepriseController(entrepriseService)).build();
    }

    @Test
    @DisplayName("POST /entreprise/add renvoie l'entreprise créée")
    void add() throws Exception {
        when(entrepriseService.addEntreprise(any(Entreprise.class))).thenReturn(Entreprise.builder().id(1L).nom("ESPRIT").build());
        mvc.perform(post("/entreprise/add").contentType(MediaType.APPLICATION_JSON).content("{\"nom\":\"ESPRIT\",\"adresse\":\"Tunis\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("ESPRIT"));
    }

    @Test
    @DisplayName("PUT /entreprise/update renvoie l'entreprise modifiée")
    void update() throws Exception {
        when(entrepriseService.updateEntreprise(any(Entreprise.class))).thenReturn(Entreprise.builder().id(1L).nom("Maj").build());
        mvc.perform(put("/entreprise/update").contentType(MediaType.APPLICATION_JSON).content("{\"id\":1,\"nom\":\"Maj\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Maj"));
    }

    @Test
    @DisplayName("GET /entreprise/get/1 renvoie l'entreprise")
    void getById() throws Exception {
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(Entreprise.builder().id(1L).nom("ESPRIT").build());
        mvc.perform(get("/entreprise/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @DisplayName("GET /entreprise/all renvoie la liste")
    void all() throws Exception {
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(new Entreprise()));
        mvc.perform(get("/entreprise/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    @DisplayName("DELETE /entreprise/delete/1 appelle le service")
    void deleteById() throws Exception {
        mvc.perform(delete("/entreprise/delete/1")).andExpect(status().isOk());
        verify(entrepriseService).deleteEntreprise(1L);
    }
}
