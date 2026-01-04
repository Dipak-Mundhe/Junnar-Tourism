package com.tourismjunnar.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tourismjunnar.model.Rating;
import com.tourismjunnar.repository.RatingRepository;


@RestController
@RequestMapping("/Rating")
@CrossOrigin(origins = "*") // ✅ IMPORTANT
public class RatingController {

    @Autowired
    private RatingRepository ratingRepository;

    @PostMapping("/add")
    public Rating addRating(@RequestBody Rating rating) {
        return ratingRepository.save(rating);
    }

    @GetMapping("/all")
    public List<Rating> getAllRating() {
        return ratingRepository.findAll();
    }
}