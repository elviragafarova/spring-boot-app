package com.example.ms14project.ms.controller;

import com.example.ms14project.ms.dto.OrderRequestDto;
import com.example.ms14project.ms.dto.OrderResponseDto;
import com.example.ms14project.ms.service.OrderService1;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController1 {

    public final OrderService1 orderService1;

    @GetMapping
    public List<OrderResponseDto> getOrders() {
        return orderService1.getOrders();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addOrder(@RequestBody OrderRequestDto dto){
        System.out.println(dto);
        orderService1.addOrder();
    }

    @GetMapping("/{id}")
    public OrderResponseDto getOrderById(@PathVariable String id) {
        return orderService1.getOrderById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public OrderResponseDto deleteOrderById(@PathVariable String id) {
        return orderService1.getOrderById(id);
    }

    @PutMapping("/{id}")
    public OrderResponseDto updateOrderById(@PathVariable String id, @RequestBody OrderRequestDto dto) {
        return orderService1.updateOrderById(id, dto);
    }


}
