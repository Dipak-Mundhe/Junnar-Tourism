package com.tourismjunnar.service;

import com.tourismjunnar.model.TouristPlace;
import com.tourismjunnar.repository.TouristPlaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class TouristPlaceService {
    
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

	public List<TouristPlace> advancedSearch(String name, String category, String location, Double minRating) {
		// TODO Auto-generated method stub
		return null;
	}

	public Map<String, Object> getStatistics() {
		// TODO Auto-generated method stub
		return null;
	}

	public List<TouristPlace> getFeaturedPlaces(int limit) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<String> getAllCategories() {
		// TODO Auto-generated method stub
		return null;
	}

	public TouristPlace partialUpdate(Long id, Map<String, Object> updates) {
		// TODO Auto-generated method stub
		return null;
	}
}