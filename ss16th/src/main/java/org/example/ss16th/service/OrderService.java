package org.example.ss16th.service;

import org.example.ss16th.entity.*;
import org.example.ss16th.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class OrderService {
    @Autowired private ProductRepository productRepo;
    @Autowired private OrderRepository orderRepo;

    @Transactional(rollbackFor = Exception.class)
    public void checkout(String customerName, String address, Map<Long, Integer> cart) {
        Order order = new Order();
        order.setCustomerName(customerName);
        order.setAddress(address);
        order.setOrderDate(LocalDateTime.now());

        double total = 0;
        for (Map.Entry<Long, Integer> item : cart.entrySet()) {
            Product p = productRepo.findById(item.getKey()).orElseThrow();
            if (p.getStockQuantity() < item.getValue()) {
                throw new RuntimeException("Sản phẩm " + p.getName() + " không đủ hàng!");
            }
            p.setStockQuantity(p.getStockQuantity() - item.getValue());
            productRepo.save(p);
            total += p.getPrice() * item.getValue();
        }
        order.setTotalAmount(total);
        orderRepo.save(order);
    }
}