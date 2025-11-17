package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.model.ShopDto;
import com.example.demo.repository.ShopRepository;

@Service
public class ShopService {

    private final ShopRepository shopRepository;

    public ShopService(ShopRepository shopRepository) {
        this.shopRepository = shopRepository;
    }

    // 全件取得
    public List<ShopDto> getAllShops() {
        return shopRepository.findAll()
                .stream()
                .map(s -> new ShopDto(
                        s.getId(),
                        s.getName(),
                        s.getAddress(),
                        s.getCut(),
                        s.getColor()
                ))
                .collect(Collectors.toList());
    }

    // カット料金 高い順
    public List<ShopDto> getShopsByCutDesc() {
        return shopRepository.findAllByOrderByCutDesc()
                .stream()
                .map(s -> new ShopDto(
                        s.getId(),
                        s.getName(),
                        s.getAddress(),
                        s.getCut(),
                        s.getColor()
                ))
                .collect(Collectors.toList());
    }

    // カット料金 安い順
    public List<ShopDto> getShopsByCutAsc() {
        return shopRepository.findAllByOrderByCutAsc()
                .stream()
                .map(s -> new ShopDto(
                        s.getId(),
                        s.getName(),
                        s.getAddress(),
                        s.getCut(),
                        s.getColor()
                ))
                .collect(Collectors.toList());
    }
}



