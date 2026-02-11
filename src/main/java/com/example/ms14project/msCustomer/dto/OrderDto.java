package com.example.ms14project.msCustomer.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class OrderDto {
    private String productName;
    private Long productCount;

    @Override
    public String toString() {
        return "OrderDto{" +
                "productName='" + productName + '\'' +
                ", productCount=" + productCount +
                '}';
    }
}
