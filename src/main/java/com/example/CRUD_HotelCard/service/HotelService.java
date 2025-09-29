package com.example.CRUD_HotelCard.service;

import com.example.CRUD_HotelCard.model.Hotel;
import com.example.CRUD_HotelCard.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HotelService {
    
    private final HotelRepository hotelRepository;
    
    @Autowired
    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }
    
    /**
     * Получить все отели
     */
    @Transactional(readOnly = true)
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }
    
    /**
     * Получить отель по ID
     */
    @Transactional(readOnly = true)
    public Optional<Hotel> getHotelById(Long id) {
        return hotelRepository.findById(id);
    }
    
    /**
     * Создать новый отель
     */
    public Hotel createHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }
    
    /**
     * Обновить существующий отель
     */
    public Hotel updateHotel(Long id, Hotel hotelDetails) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Отель с ID " + id + " не найден"));
        
        hotel.setName(hotelDetails.getName());
        hotel.setDescription(hotelDetails.getDescription());
        hotel.setStars(hotelDetails.getStars());
        
        return hotelRepository.save(hotel);
    }
    
    /**
     * Удалить отель по ID
     */
    public void deleteHotel(Long id) {
        if (!hotelRepository.existsById(id)) {
            throw new RuntimeException("Отель с ID " + id + " не найден");
        }
        hotelRepository.deleteById(id);
    }
    
    /**
     * Проверить существование отеля по ID
     */
    @Transactional(readOnly = true)
    public boolean existsById(Long id) {
        return hotelRepository.existsById(id);
    }
    
    /**
     * Поиск отелей по названию
     */
    @Transactional(readOnly = true)
    public List<Hotel> searchHotelsByName(String name) {
        return hotelRepository.findByNameContainingIgnoreCase(name);
    }
    
    /**
     * Поиск отелей по количеству звёзд
     */
    @Transactional(readOnly = true)
    public List<Hotel> getHotelsByStars(Integer stars) {
        return hotelRepository.findByStars(stars);
    }
}
