package io.github.js.point_of_sale.domain.product;

import io.github.js.point_of_sale.common.exceptions.ValidationException;
import io.github.js.point_of_sale.domain.category.model.Category;
import io.github.js.point_of_sale.domain.category.model.CategoryRepository;
import io.github.js.point_of_sale.domain.product.dto.ProductDetail;
import io.github.js.point_of_sale.domain.product.dto.ProductForm;
import io.github.js.point_of_sale.domain.product.mapper.ProductMapper;
import io.github.js.point_of_sale.domain.product.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class ProductService {


    @Autowired
    private ProductRepository productRepository;
    @Autowired
    ProductValidator productValidator;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private CategoryRepository categoryRepository;

      public ProductDetail register(ProductForm form){

          var result = productValidator.toValidate(form);

          if(result.isInvalid()){
                throw new ValidationException(result.getInvalidData());
          }

          Product product = productMapper.toEntity(form);

          if(form.category() != null && form.category().getName() != null){
              String categoryName = form.category().getName().toLowerCase();
              Category category = categoryRepository.findByName(categoryName)
                      .orElseGet(() -> {
                          Category newCategory = new Category();
                          newCategory.setName(categoryName);
                          return categoryRepository.save(newCategory);
                      });

              product.setCategory(category);
          }
          else
          {
              product.setCategory(null);
          }
          productRepository.save(product);
          return productMapper.toDetail(product);
      }

      public ProductDetail getProduct(UUID id){
            Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found. "));
            return productMapper.toDetail(product);
      }

}
