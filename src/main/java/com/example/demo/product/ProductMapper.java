package com.example.demo.product;

import org.springframework.stereotype.Component;

/**
 * 負責 entity 互轉 DTO，可以根據情況使用例如 MapStruct 這樣的工具處理。
 */
@Component
class ProductMapper {
    public Product toEntity(ProductDTO productDTO) {
        if (productDTO == null) {
            return null;
        }
        return new Product(productDTO.id(), productDTO.name(), productDTO.description(),  productDTO.price());
    }

    public ProductDTO toDTO(Product product) {
        if (product == null) {
            return null;
        }
        return new ProductDTO(product.getId(), product.getName(), product.getDescription(), product.getPrice());
    }
}
