package com.learnwithiftekar.spring_boot_rest_api.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestDto {
    private String name;
    private String description;
    private double price;
    private String category;
}
