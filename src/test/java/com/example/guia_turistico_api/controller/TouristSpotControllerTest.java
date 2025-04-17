package com.example.guia_turistico_api.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Collections;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.example.guia_turistico_api.services.TouristSpotService;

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
	public void getAllTouristSpots_ShouldReturn200() throws Exception {
		when(touristSpotService.findAll()).thenReturn(Collections.emptyList());

		mockMvc.perform(get("/v1/tourist-spots")).andExpect(status().isOk());
	}
}