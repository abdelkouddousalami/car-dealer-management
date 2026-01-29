package com.carmanagement.controller;

import com.carmanagement.dto.CarDTO;
import com.carmanagement.service.CarService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CarControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CarService carService;

    private CarDTO carDTO;

    @BeforeEach
    void setUp() {
        carDTO = new CarDTO();
        carDTO.setId(1L);
        carDTO.setMarque("Toyota");
        carDTO.setModele("Corolla");
        carDTO.setPrix(25000.0);
        carDTO.setCarburant("Essence");
        carDTO.setImageUrl("https://example.com/car.jpg");
        carDTO.setDisponible(true);
        carDTO.setDateMiseEnVente(LocalDate.now());
    }

    @Test
    @DisplayName("Should get all cars")
    void shouldGetAllCars() throws Exception {
        List<CarDTO> cars = Arrays.asList(carDTO);
        when(carService.searchCars(null, null)).thenReturn(cars);

        mockMvc.perform(get("/api/cars"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].marque").value("Toyota"))
                .andExpect(jsonPath("$[0].modele").value("Corolla"));
    }

    @Test
    @DisplayName("Should get car by id")
    void shouldGetCarById() throws Exception {
        when(carService.getCarById(1L)).thenReturn(carDTO);

        mockMvc.perform(get("/api/cars/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.marque").value("Toyota"))
                .andExpect(jsonPath("$.modele").value("Corolla"));
    }

    @Test
    @WithMockUser(roles = "USER")
    @DisplayName("Should create car when authenticated")
    void shouldCreateCarWhenAuthenticated() throws Exception {
        when(carService.createCar(any(CarDTO.class))).thenReturn(carDTO);

        mockMvc.perform(post("/api/cars")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(carDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.marque").value("Toyota"));
    }

    @Test
    @WithMockUser(roles = "USER")
    @DisplayName("Should update car when authenticated")
    void shouldUpdateCarWhenAuthenticated() throws Exception {
        when(carService.updateCar(anyLong(), any(CarDTO.class))).thenReturn(carDTO);

        mockMvc.perform(put("/api/cars/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(carDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.marque").value("Toyota"));
    }

    @Test
    @WithMockUser(roles = "USER")
    @DisplayName("Should delete car when authenticated")
    void shouldDeleteCarWhenAuthenticated() throws Exception {
        mockMvc.perform(delete("/api/cars/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("Should return 403 when creating car without authentication")
    void shouldReturn401WhenCreatingCarWithoutAuth() throws Exception {
        mockMvc.perform(post("/api/cars")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(carDTO)))
                .andExpect(status().isForbidden());
    }
}
