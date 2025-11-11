package com.onlineshopping.controller;

import com.onlineshopping.model.Category;
import com.onlineshopping.model.Product;
import com.onlineshopping.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:3000")
public class DashboardController {
    private final DashboardService dashboardService;
    public DashboardController(DashboardService dashboardService) { this.dashboardService = dashboardService; }

    @GetMapping("/stats")
    public Map<String,Object> stats() { return dashboardService.getDashboardStats(); }

    @GetMapping("/products")
    public List<Product> products() { return dashboardService.getAllProducts(); }

    @GetMapping("/categories")
    public List<Category> categories() { return dashboardService.getAllCategories(); }
}
