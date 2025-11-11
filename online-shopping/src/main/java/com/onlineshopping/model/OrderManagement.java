package com.onlineshopping.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "ordermanagement")
public class OrderManagement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String user;

    private Long address_id;

    private Long payment_id;

    private Long product_id;  // ✅ Added this field

    private BigDecimal unit_price;

    private Integer number_of_items;

    private BigDecimal offer;

    private BigDecimal delivery_cost;

    private BigDecimal total_cost;

    private LocalDate delivery_date;

    private LocalDate order_date;

    private Long status_id;

    // ---------- Getters and Setters ----------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }

    public Long getAddress_id() { return address_id; }
    public void setAddress_id(Long address_id) { this.address_id = address_id; }

    public Long getPayment_id() { return payment_id; }
    public void setPayment_id(Long payment_id) { this.payment_id = payment_id; }

    public Long getProduct_id() { return product_id; }
    public void setProduct_id(Long product_id) { this.product_id = product_id; }

    public BigDecimal getUnit_price() { return unit_price; }
    public void setUnit_price(BigDecimal unit_price) { this.unit_price = unit_price; }

    public Integer getNumber_of_items() { return number_of_items; }
    public void setNumber_of_items(Integer number_of_items) { this.number_of_items = number_of_items; }

    public BigDecimal getOffer() { return offer; }
    public void setOffer(BigDecimal offer) { this.offer = offer; }

    public BigDecimal getDelivery_cost() { return delivery_cost; }
    public void setDelivery_cost(BigDecimal delivery_cost) { this.delivery_cost = delivery_cost; }

    public BigDecimal getTotal_cost() { return total_cost; }
    public void setTotal_cost(BigDecimal total_cost) { this.total_cost = total_cost; }

    public LocalDate getDelivery_date() { return delivery_date; }
    public void setDelivery_date(LocalDate delivery_date) { this.delivery_date = delivery_date; }

    public LocalDate getOrder_date() { return order_date; }
    public void setOrder_date(LocalDate order_date) { this.order_date = order_date; }

    public Long getStatus_id() { return status_id; }
    public void setStatus_id(Long status_id) { this.status_id = status_id; }

    // ---------- Total cost calculation ----------
    public void calculateTotalCost() {
        BigDecimal unitPrice = unit_price != null ? unit_price : BigDecimal.ZERO;
        int quantity = number_of_items != null ? number_of_items : 0;
        BigDecimal offerAmount = offer != null ? offer : BigDecimal.ZERO;
        BigDecimal deliveryCostAmount = delivery_cost != null ? delivery_cost : BigDecimal.ZERO;

        BigDecimal price = unitPrice.multiply(BigDecimal.valueOf(quantity));
        this.total_cost = price.subtract(offerAmount).add(deliveryCostAmount);
    }
}


