package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.ShopDto;
import com.example.demo.service.ShopService;

@RestController
public class ShopController {

    private final ShopService shopService;

    public ShopController(ShopService shopService) {
        this.shopService = shopService;
    }

    // 全件取得
    @GetMapping("/api/shops")
    public List<ShopDto> getShops() {
        return shopService.getAllShops();
    }

    // カット料金の高い順
    @GetMapping("/api/shops/sort/cut/desc")
    public List<ShopDto> getShopsSortByCutDesc() {
        return shopService.getShopsByCutDesc();
    }

    // カット料金の安い順
    @GetMapping("/api/shops/sort/cut/asc")
    public List<ShopDto> getShopsSortByCutAsc() {
        return shopService.getShopsByCutAsc();
    }
}
