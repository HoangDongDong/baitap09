package com._9.BTTuan09.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PageController {

    // Trang chính hiển thị danh sách User
    @GetMapping("/")
    public String home() {
        return "user"; // templates/user.html
    }

    // Trang Category - truyền userId để biết User đã chọn
    @GetMapping("/categories")
    public String categoryPage(@RequestParam("userId") Long userId, Model model) {
        model.addAttribute("userId", userId);
        return "category";
    }

    // Trang Product - truyền categoryId để mặc định lọc sản phẩm
    @GetMapping("/products")
    public String productPage(@RequestParam(value = "categoryId", required = false) Long categoryId,
                              Model model) {
        model.addAttribute("categoryId", categoryId);
        return "product";
    }
}
