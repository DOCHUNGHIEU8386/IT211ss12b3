package com.example.it211ss12b3.service.impl;

import com.example.it211ss12b3.exception.ResourceNotFoundException;
import com.example.it211ss12b3.model.Order;
import com.example.it211ss12b3.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final List<Order> orders = new ArrayList<>();

    private Long currentId = 1L;

    @Override
    public List<Order> findAll() {
        return orders;
    }

    @Override
    public Order findById(Long id) {

        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found"));
    }

    @Override
    public Order save(Order order) {

        order.setId(currentId++);

        orders.add(order);

        return order;
    }

    @Override
    public Order update(Long id, Order updatedOrder) {

        Order order = findById(id);

        order.setCustomerName(updatedOrder.getCustomerName());
        order.setProduct(updatedOrder.getProduct());
        order.setQuantity(updatedOrder.getQuantity());
        order.setTotalAmount(updatedOrder.getTotalAmount());

        return order;
    }

    @Override
    public void delete(Long id) {

        Order order = findById(id);

        orders.remove(order);
    }
}