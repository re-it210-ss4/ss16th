package org.example.ss16th.controller;

import org.example.ss16th.repository.OrderRepository;
import org.example.ss16th.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminDashboardController {
    @Autowired private OrderRepository orderRepo;
    @Autowired private ProductRepository productRepo;

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {
        // Custom Query lấy tổng doanh thu (giả định dùng HQL)
        Double totalRevenue = orderRepo.calculateTotalRevenue();
        model.addAttribute("revenue", totalRevenue != null ? totalRevenue : 0);
        model.addAttribute("topProducts", productRepo.findTop5BestSellers());
        return "admin/dashboard";
    }
}