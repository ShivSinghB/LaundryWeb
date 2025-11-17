package com.example.Laundry.service;


import org.springframework.stereotype.Service;

import com.example.Laundry.model.LaundryOrder;
import com.example.Laundry.repository.LaundryOrderRepository;

import java.util.List;

@Service
public class LaundryOrderService {

    private final LaundryOrderRepository repository;

    public LaundryOrderService(LaundryOrderRepository repository) {
        this.repository = repository;
    }

    public LaundryOrder createOrder(LaundryOrder order) {
        return repository.save(order);
    }

    public List<LaundryOrder> getAllOrders() {
        return repository.findAll();
    }

    public LaundryOrder getOrder(Long id) {
        return repository.findById(id).orElse(null);
    }

    public LaundryOrder updateOrder(Long id, LaundryOrder newOrder) {
        return repository.findById(id)
                .map(order -> {
                    order.setCustomerName(newOrder.getCustomerName());
                    order.setClothType(newOrder.getClothType());
                    order.setQuantity(newOrder.getQuantity());
                    return repository.save(order);
                })
                .orElse(null);
    }

    public String deleteOrder(Long id) {
        repository.deleteById(id);
        return "Order Deleted Successfully";
    }
}
