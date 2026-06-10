package com.vcube.productInventoryApp.dto;

import lombok.*;

@Data
@AllArgsConstructor
public class ProductResponseDTO {

    private Long id;
    private String name;
    private String category;
    private Double price;
    private Integer quantity;
}

