package com.example.inventory.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.*;
import com.example.inventory.models.Product;
public interface ProductRepo extends JpaRepository<Product ,Long> {

}
