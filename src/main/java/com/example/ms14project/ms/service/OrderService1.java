package com.example.ms14project.ms.service;

import com.example.ms14project.ms.dto.OrderRequestDto;
import com.example.ms14project.ms.dto.OrderResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService1 {
    public List<OrderResponseDto> getOrders(){
        OrderResponseDto orderResponseDto = new OrderResponseDto("123","123");
        OrderResponseDto orderResponseDto1 = new OrderResponseDto("321","321");

        List<OrderResponseDto> list = new ArrayList<>();
        list.add(orderResponseDto);
        list.add(orderResponseDto1);
        return list;
    };

    public void addOrder(){
        System.out.println("order added");
    };

    public OrderResponseDto getOrderById(String id){
        if (id.equals("123")){
            return new OrderResponseDto("123","ELECTRONIC");
        }
        else {
            return new OrderResponseDto("321","CLOTHES");
        }

    }

    public OrderResponseDto updateOrderById(String id, OrderRequestDto dto){
        var data = new OrderResponseDto("123","ELECTRONIC");
        data.setType(dto.getType());
        return data;
    };

}
