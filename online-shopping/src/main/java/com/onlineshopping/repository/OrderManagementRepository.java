package com.onlineshopping.repository;

import com.onlineshopping.model.OrderManagement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderManagementRepository extends JpaRepository<OrderManagement, Long> {}

