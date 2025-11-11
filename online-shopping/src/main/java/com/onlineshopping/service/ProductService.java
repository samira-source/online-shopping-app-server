package com.onlineshopping.service;

import org.springframework.stereotype.Service;

import com.onlineshopping.model.Product;

import java.util.List;

@Service
public class ProductService {

    private final DashboardService dashboardService;

    public ProductService(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    public List<Product> getAllProducts() {
        return dashboardService.getAllProducts();
    }
}
