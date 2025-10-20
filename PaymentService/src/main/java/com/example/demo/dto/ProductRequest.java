package com.example.demo.dto;


import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {
    private long amount;
    private long quantity;
    private String name;
    private String currency;
}
