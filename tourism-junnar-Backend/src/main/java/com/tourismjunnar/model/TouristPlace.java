package com.tourismjunnar.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "tourist_places")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TouristPlace {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String category;
    
    @Column(length = 1000)
    private String description;
    
    private String imageUrl;
    private String location;
    private String bestTime;
    private Double rating;
    
    // For dams
    private String capacity;
    private Integer yearBuilt;
    
    // Manually add setter if Lombok isn't working
    public void setId(Long id) {
        this.id = id;
    }

	public Object getName() {
		// TODO Auto-generated method stub
		return null;
	}
}