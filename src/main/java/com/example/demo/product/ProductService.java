package com.example.demo.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Autowired
    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    /**
     * 標示<code>@Transactional(readOnly = true)</code>的用意是：
     * <ul>
     *     <li>避免不必要的鎖定：因為只讀交易不會更新資料，資料庫可以優化鎖的使用。</li>
     *     <li>減少快取與日誌開銷：某些資料庫或 JPA 實作會針對只讀交易減少寫入日誌或快取更新。</li>
     *     <li>提高查詢效能：在大量查詢的情境下，標記為只讀可以讓 Hibernate 不追蹤實體狀態，減少記憶體消耗。</li>
     *     <li>避免誤操作：在只讀方法中誤寫入資料時，通常會被阻止或拋出例外。</li>
     * </ul>
     */
    @Transactional(readOnly = true)
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(productMapper::toDTO) // Convert each entity to DTO
                .collect(Collectors.toList());
    }

    @Transactional // Transaction for data modification
    public ProductDTO createProduct(ProductDTO productDTO) {
        Product product = productMapper.toEntity(productDTO); // Convert DTO to entity
        Product savedProduct = productRepository.save(product); // Use DAO to save
        return productMapper.toDTO(savedProduct); // Convert saved entity back to DTO for response
    }
}
