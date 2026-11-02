package io.github.js.point_of_sale.domain.product;

import io.github.js.point_of_sale.domain.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    Optional<Product> findByName(String name);
    Optional<Product> findByBarcode(String barcode);
    boolean existsByBarcode(String barcode);
    boolean existsByNameAndIdNot(String name, UUID id);
    boolean existsByBarcodeAndIdNot(String barcode, UUID id);

}
