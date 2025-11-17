package com.example.Laundry.controller;

import org.springframework.web.bind.annotation.*;

import com.example.Laundry.model.LaundryOrder;
import com.example.Laundry.service.LaundryOrderService;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class LaundryOrderController {

    private final LaundryOrderService service;

    public LaundryOrderController(LaundryOrderService service) {
        this.service = service;
    }

    @PostMapping
    public LaundryOrder createOrder(@RequestBody LaundryOrder order) {
        return service.createOrder(order);
    }

    @GetMapping
    public List<LaundryOrder> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/{id}")
    public LaundryOrder getOrder(@PathVariable Long id) {
        return service.getOrder(id);
    }

    @PutMapping("/{id}")
    public LaundryOrder updateOrder(@PathVariable Long id, @RequestBody LaundryOrder order) {
        return service.updateOrder(id, order);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {
        return service.deleteOrder(id);
    }
}
