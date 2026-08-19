package com.kshama.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto {

    @NotBlank(message = "Product name is mandatory")
    private String name;

    @NotNull(message = "Qty mandatory")
    private Integer qty;

    private double price;
}