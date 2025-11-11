package com.onlineshopping.service;

import org.springframework.stereotype.Service;

import com.onlineshopping.model.Category;
import com.onlineshopping.model.Product;
import com.onlineshopping.repository.CategoryRepository;
import com.onlineshopping.repository.ProductRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DashboardService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Map<String, Object> getDashboardStats() {
        List<Product> products = productRepository.findAll();
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalProducts", products.size());
        stats.put("totalStock", products.stream().mapToInt(Product::getTotalItems).sum());
        stats.put("totalValue", products.stream().mapToDouble(p -> p.getPrice() * p.getTotalItems()).sum());
        stats.put("categories", categoryRepository.findAll());
        return stats;
    }
}

