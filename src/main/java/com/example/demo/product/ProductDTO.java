package com.example.demo.product;

import java.math.BigDecimal;

/**
 * 這個產品資料 DTO (data transfer object) 主要用來作為 API 的回傳內容，<br>
 * 通常與 internal data model 內容不同，
 * 例如：
 * <ul>
 *     <li>某個欄位的值要特別處理，例如格式不同。</li>
 *     <li>回傳欄位名稱不同。</li>
 *     <li>有異動，互不影響。</li>
 * </ul>
 * @param id 產品ID
 * @param name 產品名稱
 * @param description 產品描述
 * @param price 產品價格
 */
public record ProductDTO(Long id,
                         String name,
                         String description,
                         BigDecimal price) {
}
