package io.github.js.point_of_sale.domain.product.mapper;

import io.github.js.point_of_sale.domain.product.dto.ProductDetail;
import io.github.js.point_of_sale.domain.product.dto.ProductForm;
import io.github.js.point_of_sale.domain.product.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "category" , ignore = true)
    Product toEntity(ProductForm form);
    ProductDetail toDetail(Product product);
    @Mapping(target = "category" , ignore = true)
    void update(@MappingTarget Product product, ProductForm productForm);

}
