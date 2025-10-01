package ru.vgreshnov.pro.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductDao extends JpaRepository<Product, Long> {
    Product findByAcc(String acc);
    List<Product> findAllByUserId(Long userId);
}
