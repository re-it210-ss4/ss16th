package org.example.ss16th.controller;

import org.example.ss16th.entity.Category;
import org.example.ss16th.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Nhớ import Model
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/categories")
public class AdminCategoryController {
    @Autowired private CategoryRepository categoryRepo;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", categoryRepo.findAll());
        model.addAttribute("category", new Category());
        return "admin/category-list";
    }

    // 1. Xử lý Thêm hoặc Cập nhật (POST)
    @PostMapping("/save")
    public String save(@ModelAttribute("category") Category category, RedirectAttributes ra) {
        categoryRepo.save(category);
        ra.addFlashAttribute("success", "Lưu danh mục thành công!");
        return "redirect:/admin/categories";
    }

    // 2. Chuẩn bị dữ liệu để Sửa (GET)
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Category cat = categoryRepo.findById(id).orElseThrow();
        model.addAttribute("category", cat);
        model.addAttribute("categories", categoryRepo.findAll());
        return "admin/category-list"; // Dùng chung trang list nhưng đổ dữ liệu vào Form
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        Category cat = categoryRepo.findById(id).orElseThrow();
        if (cat.getProducts() != null && !cat.getProducts().isEmpty()) {
            ra.addFlashAttribute("error", "Không thể xóa! Danh mục này đang có sản phẩm.");
            return "redirect:/admin/categories";
        }
        categoryRepo.deleteById(id);
        ra.addFlashAttribute("success", "Xóa danh mục thành công!");
        return "redirect:/admin/categories";
    }
}