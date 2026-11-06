package io.github.js.point_of_sale.domain.product.services;

import io.github.js.point_of_sale.common.exceptions.RegisterNotFoundException;
import io.github.js.point_of_sale.common.exceptions.ValidationException;
import io.github.js.point_of_sale.domain.product.model.ProductRepository;
import io.github.js.point_of_sale.domain.product.ProductValidator;
import io.github.js.point_of_sale.domain.product.dto.ProductForm;
import io.github.js.point_of_sale.domain.product.mapper.ProductMapper;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ProductUpdateService {


    @Autowired
    private ProductRepository productRepository;

    @Autowired
    ProductValidator validator;


    @Autowired
    private ProductMapper productMapper;

    @Transactional
    public void update(UUID id, ProductForm productForm){
        var entity = productRepository.findById(id)
                .orElseThrow(RegisterNotFoundException::new);

        var result = validator.toValidateToUpdate(id, productForm);

        if(result.isInvalid()){
            throw new ValidationException(result.getInvalidData());
        }

        productMapper.update(entity , productForm);
    }

}