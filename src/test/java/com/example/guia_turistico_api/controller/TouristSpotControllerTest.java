package com.example.guia_turistico_api.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Collections;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.example.guia_turistico_api.entities.TouristSpot;
import com.example.guia_turistico_api.services.TouristSpotService;
import com.fasterxml.jackson.databind.ObjectMapper;

public class TouristSpotControllerTest {

	private MockMvc mockMvc;

	@Mock
	private TouristSpotService touristSpotService;

	@InjectMocks
	private TouristSpotController touristSpotController;

	@BeforeEach
	public void setup() {
		MockitoAnnotations.openMocks(this);
		mockMvc = MockMvcBuilders.standaloneSetup(touristSpotController).build();
	}

	@Test
	public void createTouristSpot_ShouldReturn201AndCreatedSpot() throws Exception {
		TouristSpot newSpot = new TouristSpot();
		newSpot.setId(1L);
		newSpot.setName("Praia do Futuro");
		newSpot.setDescription("Linda praia");
		newSpot.setAddress("Fortaleza");
		newSpot.setLatitude(-3.71839);
		newSpot.setLongitude(-38.5434);

		when(touristSpotService.save(any(TouristSpot.class))).thenReturn(newSpot);


mockMvc.perform(
        post("/v1/tourist-spots")
                .with(jwt().jwt(jwt -> jwt.claim("sub", "user-123"))) // simula um usuário com sub = user-123
                .contentType(MediaType.APPLICATION_JSON)
                .content(asJsonString(newSpot)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.name").value("Praia do Futuro"))
        .andExpect(jsonPath("$.latitude").value(-3.71839));

	@Test
	public void updateTouristSpot_ShouldReturn200AndUpdatedSpot() throws Exception {

		Long spotId = 1L;

		TouristSpot newSpot = new TouristSpot();
	    newSpot.setName("Praia do Futuro");
	    newSpot.setDescription("Linda praia");
	    newSpot.setAddress("Fortaleza");
	    newSpot.setLatitude(-3.71839);
	    newSpot.setLongitude(-38.5434);

	    mockMvc.perform(put("/v1/tourist-spots/{id}", spotId)
	            .contentType(MediaType.APPLICATION_JSON)
	            .content(new ObjectMapper().writeValueAsString(newSpot)))
	            .andExpect(status().isOk());
	}

	@Test
	public void getAllTouristSpots_ShouldReturn200() throws Exception {
		when(touristSpotService.findAll()).thenReturn(Collections.emptyList());

		mockMvc.perform(get("/v1/tourist-spots")).andExpect(status().isOk());
	}
	
	@Test
	public void getSpotById_ShouldReturn200() throws Exception {
		mockMvc.perform(get("/v1/tourist-spots/1"))
        .andExpect(status().isOk());
	}

	private static String asJsonString(final Object obj) {
		try {
			return new ObjectMapper().writeValueAsString(obj);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}