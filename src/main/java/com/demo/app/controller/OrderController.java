package com.demo.app.controller;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/orders")
public class OrderController {
    @PostMapping("/create") public String create() { return "Created"; }
}