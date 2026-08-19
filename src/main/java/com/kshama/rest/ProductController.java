package com.kshama.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.kshama.dto.ProductDto;
import com.kshama.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/product")
@Validated
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Create Product
    // POST: http://localhost:8080/api/product/create
    @PostMapping("/create")
    public ResponseEntity<ProductDto> createProduct(
            @Valid @RequestBody ProductDto dto) {

        ProductDto savedProduct = productService.createProduct(dto);

        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    // Fetch Active Product
    // GET: http://localhost:8080/api/product/fetch/1
    @GetMapping("/fetch/{id}")
    public ResponseEntity<ProductDto> fetchProduct(
            @PathVariable long id) {

        ProductDto product = productService.fetchActiveRecords(id);

        return new ResponseEntity<>(product, HttpStatus.OK);
    }
}