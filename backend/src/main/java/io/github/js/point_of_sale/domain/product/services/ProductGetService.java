package io.github.js.point_of_sale.domain.product.services;

import io.github.js.point_of_sale.common.exceptions.RegisterNotFoundException;
import io.github.js.point_of_sale.domain.product.ProductRepository;
import io.github.js.point_of_sale.domain.product.dto.ProductDetail;
import io.github.js.point_of_sale.domain.product.dto.ProductForm;
import io.github.js.point_of_sale.domain.product.mapper.ProductMapper;
import io.github.js.point_of_sale.domain.product.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class ProductGetService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;



    public ProductDetail ProductById(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(RegisterNotFoundException::new);
        return productMapper.toDetail(product);
    }

    public ProductDetail ProductByName(String name){
        Product product = productRepository.findByName(name).orElseThrow(RegisterNotFoundException::new);
        return productMapper.toDetail(product);
    }

    public ProductDetail ProductByBarcode(String barcode){
       Product product = productRepository.findByBarcode(barcode).orElseThrow(RegisterNotFoundException::new);

       return productMapper.toDetail(product);
    }
}
