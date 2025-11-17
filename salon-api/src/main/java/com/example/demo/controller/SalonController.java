package com.example.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SalonController {

    /**
     * /shops にアクセスしたときに
     * shops.html を表示するメソッド
     */
    @GetMapping("/shops")
    public String showShops(Model model) {
        
        List<Map<String, Object>> shops = List.of(
                Map.of("name", "美容院A", "cut", 4500, "color", 6500),
                Map.of("name", "美容院B", "cut", 4000, "color", 6200),
                Map.of("name", "美容院C", "cut", 4800, "color", 7000)
        );

        // データを Thymeleaf に渡す
        model.addAttribute("shops", shops);

        // resources/templates/shops.html を表示
        return "shops";
    }
}

