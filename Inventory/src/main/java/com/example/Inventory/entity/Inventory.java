package com.example.Inventory.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "inventory")

public class Inventory {
    @Id
    private Long productCode;
    private Integer stock;

    public Inventory() {
    }

    public Inventory(Long productCode, Integer stock) {
        this.productCode = productCode;
        this.stock = stock;
    }

    public Long getProductCode() {
        return productCode;
    }

    public void setProductCode(Long productCode) {
        this.productCode = productCode;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
