package com.uade.tpo.demo.repository;
import org.springframework.stereotype.Repository;
//agregado
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


import com.uade.tpo.demo.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByPrecioBetween(Double min, Double max);
}
