package com.example.java_portfolio;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PortfolioController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("myName", "Rinae");
        model.addAttribute("myTitle", "BICT Student & Java Developer");
        return "index"; 
    }
}