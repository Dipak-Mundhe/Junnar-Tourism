package com.tourismjunnar.repository;

import com.tourismjunnar.model.TouristPlace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TouristPlaceRepository extends JpaRepository<TouristPlace, Long> {
    
    // Existing methods
    List<TouristPlace> findByCategory(String category);
    List<TouristPlace> findByNameContainingIgnoreCase(String name);
    
    // New methods
    List<TouristPlace> findByLocationContainingIgnoreCase(String location);
    
    List<TouristPlace> findByRatingGreaterThanEqual(Double minRating);
    
    List<TouristPlace> findByCategoryAndRatingGreaterThanEqual(String category, Double minRating);
    
    @Query("SELECT DISTINCT p.category FROM TouristPlace p")
    List<String> findDistinctCategories();
    
    @Query("SELECT p FROM TouristPlace p WHERE " +
           "(:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:category IS NULL OR LOWER(p.category) = LOWER(:category)) AND " +
           "(:location IS NULL OR LOWER(p.location) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
           "(:minRating IS NULL OR p.rating >= :minRating)")
    List<TouristPlace> searchPlaces(
            @Param("name") String name,
            @Param("category") String category,
            @Param("location") String location,
            @Param("minRating") Double minRating);
}