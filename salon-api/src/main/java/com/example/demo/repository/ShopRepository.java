package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Shop;

@Repository
public interface ShopRepository extends JpaRepository<Shop, Long> {

    // カット料金 高い順
    List<Shop> findAllByOrderByCutDesc();

    // カット料金 安い順
    List<Shop> findAllByOrderByCutAsc();
}
