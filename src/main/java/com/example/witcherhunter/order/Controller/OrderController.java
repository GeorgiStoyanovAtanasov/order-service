package com.example.witcherhunter.order.Controller;

import com.example.witcherhunter.order.Dto.OrderDTO;
import com.example.witcherhunter.order.Dto.OrderDTOFromFE;
import com.example.witcherhunter.order.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@CrossOrigin
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping("/saveOrder")
    public ResponseEntity<OrderDTO> saveOrder(@RequestBody OrderDTOFromFE orderDTOFromFE){
        OrderDTO orderDTO = orderService.saveOrderToDb(orderDTOFromFE);
        return new ResponseEntity<>(orderDTO, HttpStatus.CREATED);
    }
}
