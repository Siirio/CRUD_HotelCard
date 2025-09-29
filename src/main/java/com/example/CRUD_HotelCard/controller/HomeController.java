package com.example.CRUD_HotelCard.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    /**
     * Перенаправление с корневого URL на главную страницу отелей
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/hotels/";
    }
}
