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

    public TouristSpot update(String id, TouristSpot updated) {
        return repository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setDescription(updated.getDescription());
            existing.setAddress(updated.getAddress());
            existing.setLatitude(updated.getLatitude());
            existing.setLongitude(updated.getLongitude());
//            existing.setPhotos(updated.getPhotos());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("tourist_spot_id_not_founded"));
    }
    
    public List<TouristSpot> findAll() {
        return repository.findAll();
    }
}