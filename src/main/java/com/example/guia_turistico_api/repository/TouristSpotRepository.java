package com.example.guia_turistico_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.guia_turistico_api.entities.TouristSpot;

public interface TouristSpotRepository extends JpaRepository<TouristSpot, String> {}
