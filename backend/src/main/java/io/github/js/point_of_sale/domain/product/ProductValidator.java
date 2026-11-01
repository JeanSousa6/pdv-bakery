package io.github.js.point_of_sale.domain.product;


import io.github.js.point_of_sale.common.validation.InvalidData;
import io.github.js.point_of_sale.common.validation.ValidationResult;
import io.github.js.point_of_sale.domain.product.dto.ProductForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductValidator {

    @Autowired
    private ProductRepository productRepository;


    public ValidationResult toValidate(ProductForm form){
        var result = ValidationResult.newResult();

        if(productRepository.findByName(form.name()).isPresent() || productRepository.existsByBarcode(form.barcode())){
            result.add(new InvalidData( "Name or Barcode is already exists"));
        }

        return result;
    }


}
