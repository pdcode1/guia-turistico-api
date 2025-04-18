package com.example.guia_turistico_api.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.guia_turistico_api.entities.TouristSpot;
import com.example.guia_turistico_api.repository.TouristSpotRepository;

@Service
public class TouristSpotService {

    private final TouristSpotRepository repository;

    public TouristSpotService(TouristSpotRepository repository) {
        this.repository = repository;
    }

    public TouristSpot save(TouristSpot spot) {
        spot.setCreatedAt(LocalDateTime.now());
        return repository.save(spot);
    }

    public TouristSpot update(Long id, TouristSpot updated) {
        return repository.findById(id).map(existing -> {
        	 if (updated.getName() != null) {
                 existing.setName(updated.getName());
             }
             if (updated.getDescription() != null) {
                 existing.setDescription(updated.getDescription());
             }
             if (updated.getAddress() != null) {
                 existing.setAddress(updated.getAddress());
             }
             if (updated.getLatitude() != null) {
                 existing.setLatitude(updated.getLatitude());
             }
             if (updated.getLongitude() != null) {
                 existing.setLongitude(updated.getLongitude());
             }
             System.out.println(existing);
             return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("tourist_spot_id_not_founded"));
    }
    
    public List<TouristSpot> findAll() {
        return repository.findAll();
    }
}