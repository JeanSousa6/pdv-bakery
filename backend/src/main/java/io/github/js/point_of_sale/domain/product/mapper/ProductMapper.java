package io.github.js.point_of_sale.domain.product.mapper;

import io.github.js.point_of_sale.domain.product.dto.ProductDetail;
import io.github.js.point_of_sale.domain.product.dto.ProductForm;
import io.github.js.point_of_sale.domain.product.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;


@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toEntity(ProductForm form);
    ProductDetail toDetail(Product product);
    void update(@MappingTarget Product product, ProductForm productForm);

}
