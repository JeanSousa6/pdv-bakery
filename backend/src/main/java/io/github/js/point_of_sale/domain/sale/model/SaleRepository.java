package io.github.js.point_of_sale.domain.sale.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SaleRepository extends JpaRepository<Sale , UUID> {


}
