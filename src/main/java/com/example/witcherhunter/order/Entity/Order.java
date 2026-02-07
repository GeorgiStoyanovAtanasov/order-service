package com.example.witcherhunter.order.Entity;

import com.example.witcherhunter.order.Dto.FoodItemDTO;
import com.example.witcherhunter.order.Dto.Restaurant;
import com.example.witcherhunter.order.Dto.UserDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document("order")
public class Order {
    private Integer orderId;
    private List<FoodItemDTO> foodItemsList;
    private Restaurant restaurant;
    private UserDTO userDTO;
}
