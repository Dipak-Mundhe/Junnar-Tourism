package com.tourismjunnar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tourismjunnar.model.Rating;

public interface RatingRepository extends JpaRepository<Rating, Long> {
}
