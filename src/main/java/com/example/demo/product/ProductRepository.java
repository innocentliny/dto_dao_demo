package com.example.demo.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * 這是只針對產品資料進行 CRUD 的 DAO (data access object)，
 * 不用管資料存到哪裡並隱藏實作複雜性。
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
