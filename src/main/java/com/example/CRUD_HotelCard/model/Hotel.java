package com.example.CRUD_HotelCard.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "hotels")
public class Hotel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Название отеля не может быть пустым")
    @Size(max = 255, message = "Название отеля не может превышать 255 символов")
    @Column(nullable = false)
    private String name;
    
    @Size(max = 1000, message = "Описание не может превышать 1000 символов")
    @Column(length = 1000)
    private String description;
    
    @Min(value = 1, message = "Количество звёзд должно быть от 1 до 5")
    @Max(value = 5, message = "Количество звёзд должно быть от 1 до 5")
    @Column(nullable = false)
    private Integer stars;
    
    // Конструкторы
    public Hotel() {}
    
    public Hotel(String name, String description, Integer stars) {
        this.name = name;
        this.description = description;
        this.stars = stars;
    }
    
    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Integer getStars() {
        return stars;
    }
    
    public void setStars(Integer stars) {
        this.stars = stars;
    }
    
    @Override
    public String toString() {
        return "Hotel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", stars=" + stars +
                '}';
    }
}
