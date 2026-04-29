package com.example.SpringEcom.repo;

import com.example.SpringEcom.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
    List<Product> findByNameContainingOrDescriptionContainingOrBrandContainingOrCategoryContaining(
            String name,
            String description,
            String brand,
            String category
    );}
