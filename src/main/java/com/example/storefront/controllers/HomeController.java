package com.example.storefront.controllers;

import com.example.storefront.services.GreetingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final GreetingService greetingService;

    public HomeController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("storeName", "My Storefront");
        model.addAttribute("tagLine", "This is my Storefront");
        model.addAttribute("greeting", greetingService.getGreeting());
        return "home";
    }
}
