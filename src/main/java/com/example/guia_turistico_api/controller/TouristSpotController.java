package com.example.guia_turistico_api.controller;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.guia_turistico_api.entities.TouristSpot;
import com.example.guia_turistico_api.services.TouristSpotService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/v1/tourist-spots")
public class TouristSpotController {

	private final TouristSpotService service;

	public TouristSpotController(TouristSpotService service) {
		this.service = service;
	}

	@PostMapping
	public TouristSpot create(@RequestBody TouristSpot spot,@AuthenticationPrincipal OAuth2User principal ) {
		return service.save(spot, principal);
	}

	@CrossOrigin(origins = "http://localhost:5173")
	@PutMapping("/{id}")
	public TouristSpot update(@PathVariable("id") Long id, @RequestBody TouristSpot spot) {
		return service.update(id, spot);
	}

	@GetMapping
	public List<TouristSpot> getAll() {
		return service.findAll();
	}

	@GetMapping("/{id}")
	public TouristSpot getById(@PathVariable("id") Long id) {
		return service.findById(id);
	}

}