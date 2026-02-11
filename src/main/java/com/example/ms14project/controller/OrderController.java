package com.example.ms14project.controller;
import com.example.ms14project.entity.Order;
import com.example.ms14project.service.OrderService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/ms14")
public class OrderController {

    public final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/salam")
    public String getName(){
        return orderService.getName();
    }

    @GetMapping("/all")
    public List<Order> getOrders(){
        return orderService.getOrders();
    }

    @DeleteMapping("/sagol")
    public void deleteName(){
        System.out.println("delete name");
    }
}
