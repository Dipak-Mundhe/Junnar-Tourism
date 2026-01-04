package com.tourismjunnar.controller;

import com.tourismjunnar.model.TouristPlace;
import com.tourismjunnar.service.TouristPlaceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tourist-places")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class TouristPlaceController {
    
    private static final Logger logger = LoggerFactory.getLogger(TouristPlaceController.class);
    
    @Autowired
    private TouristPlaceService service;
    
    /**
     * Get all tourist places with optional pagination
     */
    @GetMapping
    public ResponseEntity<List<TouristPlace>> getAllPlaces(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        logger.info("Fetching all tourist places - Page: {}, Size: {}", page, size);
        List<TouristPlace> places = service.getAllPlaces();
        return ResponseEntity.ok(places);
    }
    
    /**
     * Get tourist place by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<TouristPlace> getPlaceById(@PathVariable Long id) {
        logger.info("Fetching tourist place with ID: {}", id);
        TouristPlace place = service.getPlaceById(id);
        if (place != null) {
            return ResponseEntity.ok(place);
        }
        logger.warn("Tourist place not found with ID: {}", id);
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Get places by category
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<TouristPlace>> getPlacesByCategory(@PathVariable String category) {
        logger.info("Fetching tourist places by category: {}", category);
        List<TouristPlace> places = service.getPlacesByCategory(category);
        return ResponseEntity.ok(places);
    }
    
    /**
     * Search places by keyword (name)
     */
    @GetMapping("/search")
    public ResponseEntity<List<TouristPlace>> searchPlaces(@RequestParam String keyword) {
        logger.info("Searching tourist places with keyword: {}", keyword);
        List<TouristPlace> places = service.searchPlaces(keyword);
        return ResponseEntity.ok(places);
    }
    
    /**
     * Advanced search with multiple criteria
     */
    @GetMapping("/advanced-search")
    public ResponseEntity<List<TouristPlace>> advancedSearch(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Double minRating) {
        logger.info("Advanced search - Name: {}, Category: {}, Location: {}, MinRating: {}", 
                    name, category, location, minRating);
        List<TouristPlace> places = service.advancedSearch(name, category, location, minRating);
        return ResponseEntity.ok(places);
    }
    
    /**
     * Create new tourist place
     */
    @PostMapping
    public ResponseEntity<TouristPlace> createPlace(@Valid @RequestBody TouristPlace place) {
        logger.info("Creating new tourist place: {}", place.getName());
        TouristPlace createdPlace = service.savePlace(place);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPlace);
    }
    
    /**
     * Update existing tourist place
     */
    @PutMapping("/{id}")
    public ResponseEntity<TouristPlace> updatePlace(
            @PathVariable Long id,
            @Valid @RequestBody TouristPlace place) {
        logger.info("Updating tourist place with ID: {}", id);
        
        // Check if place exists
        TouristPlace existingPlace = service.getPlaceById(id);
        if (existingPlace == null) {
            logger.warn("Cannot update - Tourist place not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        
        place.setId(id);
        TouristPlace updatedPlace = service.savePlace(place);
        return ResponseEntity.ok(updatedPlace);
    }
    
    /**
     * Partial update of tourist place
     */
    @PatchMapping("/{id}")
    public ResponseEntity<TouristPlace> partialUpdatePlace(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {
        logger.info("Partially updating tourist place with ID: {}", id);
        
        TouristPlace existingPlace = service.getPlaceById(id);
        if (existingPlace == null) {
            return ResponseEntity.notFound().build();
        }
        
        TouristPlace updatedPlace = service.partialUpdate(id, updates);
        return ResponseEntity.ok(updatedPlace);
    }
    
    /**
     * Delete tourist place by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlace(@PathVariable Long id) {
        logger.info("Deleting tourist place with ID: {}", id);
        
        TouristPlace existingPlace = service.getPlaceById(id);
        if (existingPlace == null) {
            logger.warn("Cannot delete - Tourist place not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        
        service.deletePlace(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Get all unique categories
     */
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getAllCategories() {
        logger.info("Fetching all unique categories");
        List<String> categories = service.getAllCategories();
        return ResponseEntity.ok(categories);
    }
    
    /**
     * Get statistics about tourist places
     */
    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        logger.info("Fetching tourist places statistics");
        Map<String, Object> statistics = service.getStatistics();
        return ResponseEntity.ok(statistics);
    }
    
    /**
     * Get featured/top-rated places
     */
    @GetMapping("/featured")
    public ResponseEntity<List<TouristPlace>> getFeaturedPlaces(
            @RequestParam(defaultValue = "5") int limit) {
        logger.info("Fetching {} featured tourist places", limit);
        List<TouristPlace> featuredPlaces = service.getFeaturedPlaces(limit);
        return ResponseEntity.ok(featuredPlaces);
    }
}