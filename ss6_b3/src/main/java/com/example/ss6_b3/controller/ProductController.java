package com.example.ss6_b3.controller;

import com.example.ss6_b3.model.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {
    @GetMapping({"/", "/products/add"})
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "addProduct";
    }

    @PostMapping("/products/add")
    public String handleAddForm(@ModelAttribute("product") Product product, Model model) {
        // Ở đây tạm thời mình chỉ hiển thị ra view.jsp
        model.addAttribute("product", product);
        return "view";
    }
}

