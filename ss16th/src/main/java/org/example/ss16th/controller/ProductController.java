package org.example.ss16th.controller;

import org.example.ss16th.entity.Product;
import org.example.ss16th.repository.CategoryRepository;
import org.example.ss16th.repository.ProductRepository;
import org.example.ss16th.repository.ProductSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private CategoryRepository categoryRepo;

    @GetMapping("/products")
    public String listProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        // 1. Tạo Specification để tìm kiếm động (Mục 4 SRS)
        Specification<Product> spec = Specification.where(ProductSpecification.hasName(name))
                .and(ProductSpecification.hasPriceUnder(maxPrice))
                .and(ProductSpecification.hasCategory(categoryId));

        // 2. Thiết lập phân trang (Mục 3.1 SRS)
        Pageable pageable = PageRequest.of(page, 5);
        Page<Product> productPage = productRepo.findAll(spec, pageable);

        // 3. Đẩy dữ liệu sang View (Thymeleaf/JSP)
        model.addAttribute("products", productPage.getContent());
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("currentPage", page);
        model.addAttribute("categories", categoryRepo.findAll());

        // Giữ lại các tham số tìm kiếm để thanh phân trang không bị mất lọc
        model.addAttribute("name", name);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("categoryId", categoryId);

        return "products";
    }
}