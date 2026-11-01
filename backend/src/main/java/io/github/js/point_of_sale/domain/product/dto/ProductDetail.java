package io.github.js.point_of_sale.domain.product.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.github.js.point_of_sale.domain.category.dto.CategoryForm;
import io.github.js.point_of_sale.domain.category.model.Category;

import java.math.BigDecimal;

public record ProductDetail(String id,
                            String name,
                            BigDecimal price,
                            Integer stockQuantity,
                            String barcode,
                            Category category,
                            boolean status) {

}
