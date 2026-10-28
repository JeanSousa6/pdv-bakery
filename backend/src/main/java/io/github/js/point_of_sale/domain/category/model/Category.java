package io.github.js.point_of_sale.domain.category.model;


import io.github.js.point_of_sale.domain.product.model.Product;
import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tb_category")
public class CategoryEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false , length = 40)
    private String name;


    @OneToMany(mappedBy = "category" , cascade = CascadeType.ALL)
    private List<Product> products;

    public CategoryEntity(){

    }

    public CategoryEntity(String name) {
        this.name = name;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
