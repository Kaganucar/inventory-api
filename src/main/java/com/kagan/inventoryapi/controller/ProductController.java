package com.kagan.inventoryapi.controller;

import com.kagan.inventoryapi.entity.Product;
import com.kagan.inventoryapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public List<Product> getAll(){
        return productService.getAll();
    }

    @PostMapping
    public Product create(@RequestBody Product product){
        return productService.create(product);
    }
}
