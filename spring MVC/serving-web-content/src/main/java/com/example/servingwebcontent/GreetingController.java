package com.example.servingwebcontent;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GreetingController {
    @GetMapping("/greeting")
    public String showGreeting(
            @RequestParam(name = "name", defaultValue = "World") String visitor,
            Model model) {
        model.addAttribute("visitor", visitor);
        return "greeting";
    }
}