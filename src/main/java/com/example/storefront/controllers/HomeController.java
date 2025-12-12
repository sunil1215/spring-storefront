package com.example.storefront.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("storeName", "My Storefront");
        model.addAttribute("tagLine", "This is my Storefront");
        return "home";
    }
}
