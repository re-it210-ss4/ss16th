package org.example.ss16th.controller;

import org.example.ss16th.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/cart")
public class CartController {
    @Autowired private OrderService orderService;

    @PostMapping("/add/{id}")
    public String addToCart(@PathVariable Long id, HttpSession session) {
        Map<Long, Integer> cart = (Map<Long, Integer>) session.getAttribute("cart");
        if (cart == null) cart = new HashMap<>();
        cart.put(id, cart.getOrDefault(id, 0) + 1);
        session.setAttribute("cart", cart);
        return "redirect:/products";
    }

    @PostMapping("/checkout")
    public String doCheckout(@RequestParam String name, @RequestParam String address,
                             HttpSession session, RedirectAttributes ra) {
        Map<Long, Integer> cart = (Map<Long, Integer>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) return "redirect:/products";

        try {
            orderService.checkout(name, address, cart);
            session.removeAttribute("cart");
            ra.addFlashAttribute("success", "Đặt hàng thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/cart/view";
        }
        return "redirect:/products";
    }
}