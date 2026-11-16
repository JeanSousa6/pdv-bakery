package io.github.js.point_of_sale.domain.product;


import io.github.js.point_of_sale.common.validation.InvalidData;
import io.github.js.point_of_sale.common.validation.ValidationResult;
import io.github.js.point_of_sale.domain.product.dto.ProductForm;
import io.github.js.point_of_sale.domain.product.model.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ProductValidator {

    @Autowired
    private ProductRepository productRepository;


    public ValidationResult toValidate(ProductForm form){
        var result = ValidationResult.newResult();

        boolean nameExists = productRepository.findByName(form.name()).isPresent();
        boolean barcodeExists = form.barcode() != null && productRepository.existsByBarcode(form.barcode());

        if(nameExists || barcodeExists){
            result.add(new InvalidData( "Name or Barcode is already exists"));
        }

        return result;
    }

    public ValidationResult toValidateToUpdate (UUID id, ProductForm form){
        var result = ValidationResult.newResult();

        boolean nameExists = productRepository.existsByNameAndIdNot(form.name(), id);
        boolean barcodeExists = productRepository.existsByBarcodeAndIdNot(form.barcode() , id);

        if(nameExists || barcodeExists){
            result.add(new InvalidData("Name or barcode is already exist"));
        }

        return result;
    }

}
