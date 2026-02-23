package com.example.demo.product;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 這是一個代表產品的 JPA entity，也是一個 domain model。
 */
@Entity
@Table(name = "Product")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;
    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    /**
     * 未來新增的欄位，也不會影響其他沒用到的商業邏輯。
     */
    private LocalDateTime createdDttm;

    public Product() {
    }

    public Product(Long id, String name, String description, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.createdDttm = LocalDateTime.now();
    }
}
