package com.example.witcherhunter.order.Service;

import com.example.witcherhunter.order.Dto.OrderDTO;
import com.example.witcherhunter.order.Dto.OrderDTOFromFE;
import com.example.witcherhunter.order.Dto.UserDTO;
import com.example.witcherhunter.order.Entity.Order;
import com.example.witcherhunter.order.Mapper.OrderMapper;
import com.example.witcherhunter.order.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    @Autowired
    OrderRepository orderRepository;
    @Autowired
    SequenceGenerator sequenceGenerator;

    @Autowired
    RestTemplate restTemplate;

    public OrderDTO saveOrderToDb(OrderDTOFromFE orderDTOFromFE) {

        Integer newOrderId = sequenceGenerator.generateNextOrderId();

        UserDTO userDTO = fetchUserDTOFromUserMS(orderDTOFromFE.getUserId());

        Order orderToBeSaved = new Order(newOrderId, orderDTOFromFE.getFoodItemList(), orderDTOFromFE.getRestaurant(), userDTO);
        orderRepository.save(orderToBeSaved);

        return OrderMapper.INSTANCE.mapOrderToOrderDTO(orderToBeSaved);
    }

    private UserDTO fetchUserDTOFromUserMS(Integer userId) {
        return restTemplate.getForObject("http://USER-SERVICE/user/fetchUserById/" + userId, UserDTO.class);
    }
}
