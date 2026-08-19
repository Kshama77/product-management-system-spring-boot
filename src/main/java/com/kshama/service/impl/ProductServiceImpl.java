package com.kshama.service.impl;

import org.springframework.stereotype.Service;

import com.kshama.dto.ProductDto;
import com.kshama.entity.Product;
import com.kshama.exception.ResourceNotFound;
import com.kshama.repo.ProductRepository;
import com.kshama.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    private Product toMapEntity(ProductDto dto) {

        Product product = new Product();

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setQty(dto.getQty());

        return product;
    }

    private ProductDto toMapDto(Product product) {

        ProductDto dto = new ProductDto();

        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setQty(product.getQty());

        return dto;
    }

    @Override
    public ProductDto createProduct(ProductDto dto) {

        Product product = toMapEntity(dto);

        // Soft delete = false means active record
        product.setDeleted(false);

        Product savedProduct = productRepository.save(product);

        return toMapDto(savedProduct);
    }

    @Override
    public ProductDto fetchActiveRecords(long id) {

        Product product = productRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFound("Record not exist: " + id));

        return toMapDto(product);
    }
}