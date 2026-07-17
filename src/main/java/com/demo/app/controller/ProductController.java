package com.demo.app.controller;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/products")
public class ProductController {
    @GetMapping("/list") public String list() { return "List"; }
}