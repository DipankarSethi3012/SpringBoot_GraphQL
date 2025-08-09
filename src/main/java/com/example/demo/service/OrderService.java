package com.example.demo.service;

import com.example.demo.helper.ExceptionHandler;
import com.example.demo.modal.Order;
import com.example.demo.repo.OrderRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepo orderRepo;

    public OrderService(OrderRepo orderRepo) {
        this.orderRepo = orderRepo;
    }

    public Order createOrder(Order order) {
        return orderRepo.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    public Order getOrder(Long orderId) {
        return orderRepo.findById(orderId).orElseThrow(ExceptionHandler::throwResourceNotFoundException);
    }

    public boolean deleteOrder(Long orderId) {
        Order order = getOrder(orderId);
        orderRepo.delete(order);
        return true;
    }
}
