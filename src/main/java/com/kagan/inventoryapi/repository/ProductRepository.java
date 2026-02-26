package com.kagan.inventoryapi.repository;

import com.kagan.inventoryapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
}
