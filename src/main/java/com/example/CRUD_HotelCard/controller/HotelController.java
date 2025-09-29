package com.example.CRUD_HotelCard.controller;

import com.example.CRUD_HotelCard.model.Hotel;
import com.example.CRUD_HotelCard.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/hotels")
@Tag(name = "Hotel Management", description = "API для управления отелями")
public class HotelController {
    
    private final HotelService hotelService;
    
    @Autowired
    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }
    
    // ========== WEB ENDPOINTS (для HTML страниц) ==========
    
    /**
     * Главная страница со списком отелей
     */
    @GetMapping("/")
    public String home(Model model) {
        List<Hotel> hotels = hotelService.getAllHotels();
        model.addAttribute("hotels", hotels);
        model.addAttribute("newHotel", new Hotel());
        return "index";
    }
    
    /**
     * Страница конкретного отеля
     */
    @GetMapping("/{id}")
    public String getHotel(@PathVariable Long id, Model model) {
        Optional<Hotel> hotel = hotelService.getHotelById(id);
        if (hotel.isPresent()) {
            model.addAttribute("hotel", hotel.get());
            return "hotel-details";
        } else {
            return "error";
        }
    }
    
    /**
     * Создание нового отеля (POST из формы)
     */
    @PostMapping("/")
    public String createHotel(@ModelAttribute @Valid Hotel hotel, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            List<Hotel> hotels = hotelService.getAllHotels();
            model.addAttribute("hotels", hotels);
            model.addAttribute("newHotel", hotel);
            return "index";
        }
        
        hotelService.createHotel(hotel);
        return "redirect:/hotels/";
    }
    
    /**
     * Удаление отеля
     */
    @PostMapping("/{id}/delete")
    public String deleteHotel(@PathVariable Long id) {
        hotelService.deleteHotel(id);
        return "redirect:/hotels/";
    }
    
    // ========== REST API ENDPOINTS ==========
    
    /**
     * Получить все отели (JSON)
     */
    @GetMapping("/api")
    @ResponseBody
    @Operation(summary = "Получить все отели", description = "Возвращает список всех отелей в формате JSON")
    @ApiResponse(responseCode = "200", description = "Список отелей успешно получен")
    public ResponseEntity<List<Hotel>> getAllHotelsApi() {
        List<Hotel> hotels = hotelService.getAllHotels();
        return ResponseEntity.ok(hotels);
    }
    
    /**
     * Получить отель по ID (JSON)
     */
    @GetMapping("/api/{id}")
    @ResponseBody
    @Operation(summary = "Получить отель по ID", description = "Возвращает отель по указанному ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Отель найден"),
        @ApiResponse(responseCode = "404", description = "Отель не найден")
    })
    public ResponseEntity<Hotel> getHotelApi(
            @Parameter(description = "ID отеля") @PathVariable Long id) {
        Optional<Hotel> hotel = hotelService.getHotelById(id);
        return hotel.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Создать новый отель (JSON)
     */
    @PostMapping("/api")
    @ResponseBody
    @Operation(summary = "Создать новый отель", description = "Создает новый отель")
    @ApiResponse(responseCode = "201", description = "Отель успешно создан")
    public ResponseEntity<Hotel> createHotelApi(@Valid @RequestBody Hotel hotel) {
        Hotel createdHotel = hotelService.createHotel(hotel);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdHotel);
    }
    
    /**
     * Обновить отель (JSON) - PUT запрос
     */
    @PutMapping("/api/{id}")
    @ResponseBody
    @Operation(summary = "Обновить отель", description = "Обновляет существующий отель по ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Отель успешно обновлен"),
        @ApiResponse(responseCode = "404", description = "Отель не найден")
    })
    public ResponseEntity<Hotel> updateHotelApi(
            @Parameter(description = "ID отеля") @PathVariable Long id,
            @Valid @RequestBody Hotel hotelDetails) {
        try {
            Hotel updatedHotel = hotelService.updateHotel(id, hotelDetails);
            return ResponseEntity.ok(updatedHotel);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Удалить отель (JSON)
     */
    @DeleteMapping("/api/{id}")
    @ResponseBody
    @Operation(summary = "Удалить отель", description = "Удаляет отель по указанному ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Отель успешно удален"),
        @ApiResponse(responseCode = "404", description = "Отель не найден")
    })
    public ResponseEntity<Void> deleteHotelApi(
            @Parameter(description = "ID отеля") @PathVariable Long id) {
        try {
            hotelService.deleteHotel(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
