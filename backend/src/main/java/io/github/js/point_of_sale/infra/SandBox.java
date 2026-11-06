package io.github.js.point_of_sale.infra;


import io.github.js.point_of_sale.domain.category.model.CategoryRepository;
import io.github.js.point_of_sale.domain.product.model.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SandBox implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;





    @Override
    public void run(String... args) throws Exception {

    }
}
