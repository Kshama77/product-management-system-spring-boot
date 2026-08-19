package com.kshama.service;

import com.kshama.dto.ProductDto;

public interface ProductService {

    ProductDto createProduct(ProductDto dto);

    ProductDto fetchActiveRecords(long id);
}