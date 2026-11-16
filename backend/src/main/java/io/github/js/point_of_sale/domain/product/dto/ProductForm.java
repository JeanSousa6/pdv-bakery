package io.github.js.point_of_sale.domain.product.dto;

import io.github.js.point_of_sale.domain.category.dto.CategoryForm;
import io.github.js.point_of_sale.domain.category.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.UUID;



public record ProductForm(
        @NotBlank(message = "Required field")
        String name,
        @NotNull
        @PositiveOrZero
        BigDecimal price,
        @NotNull
        @PositiveOrZero
        Integer stockQuantity,
        String barcode,
        String category,
        Boolean status)

        {

        public ProductForm {
                if (name != null)
                        name = name.trim();
                if (barcode != null)
                        barcode = barcode.trim();
                if(category != null && category.isBlank())
                        category = null;
        }
}
