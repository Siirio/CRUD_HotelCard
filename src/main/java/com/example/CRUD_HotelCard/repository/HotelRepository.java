package com.example.CRUD_HotelCard.repository;

import com.example.CRUD_HotelCard.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    
    /**
     * Поиск отелей по названию (без учета регистра)
     */
    List<Hotel> findByNameContainingIgnoreCase(String name);
    
    /**
     * Поиск отелей по количеству звёзд
     */
    List<Hotel> findByStars(Integer stars);
    
    /**
     * Поиск отелей с количеством звёзд больше или равным указанному
     */
    List<Hotel> findByStarsGreaterThanEqual(Integer stars);
}
