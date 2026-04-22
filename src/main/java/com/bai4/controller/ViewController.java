package com.bai4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/expired-page")
    public String expiredPage() {
        return "redirect:/expired-medicines.html";
    }
}
