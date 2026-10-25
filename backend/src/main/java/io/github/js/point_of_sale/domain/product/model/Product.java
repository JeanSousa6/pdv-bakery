package io.github.js.point_of_sale.domain.product.model;


import io.github.js.point_of_sale.domain.category.model.CategoryEntity;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "tb_product")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false , length = 40)
    private String name;
    @Column(nullable = false)
    private Double price;
    @Column(nullable = false)
    private Integer stockQuantity;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private CategoryEntity category;



}
