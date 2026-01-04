package com.tourismjunnar.controller;

import com.tourismjunnar.model.TouristPlace;
import com.tourismjunnar.repository.TouristPlaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ContactController {
    
    @Autowired
    private TouristPlaceRepository repository;
    
    public List<TouristPlace> getAllPlaces() {
        return repository.findAll();
    }
    
    public TouristPlace getPlaceById(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    public List<TouristPlace> getPlacesByCategory(String category) {
        return repository.findByCategory(category);
    }
    
    public List<TouristPlace> searchPlaces(String keyword) {
        return repository.findByNameContainingIgnoreCase(keyword);
    }
    
    public TouristPlace savePlace(TouristPlace place) {
        return repository.save(place);
    }
    
    public void deletePlace(Long id) {
        repository.deleteById(id);
    }
}