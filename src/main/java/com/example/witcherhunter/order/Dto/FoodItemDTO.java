package com.example.witcherhunter.order.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoodItemDTO {
    private Long id;
    private String itemName;
    private String itemDescription;
    private Boolean isVeg;
    private BigDecimal price;
    private Long restaurantId;
    private Integer quantity;
}
