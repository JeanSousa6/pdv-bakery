package io.github.js.point_of_sale.domain.product.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product , UUID> {


}
