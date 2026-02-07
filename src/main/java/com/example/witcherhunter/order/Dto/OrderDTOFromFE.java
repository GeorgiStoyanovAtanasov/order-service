package com.example.witcherhunter.order.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTOFromFE {
    private List<FoodItemDTO> foodItemList;
    private Integer userId;
    private Restaurant restaurant;
}
