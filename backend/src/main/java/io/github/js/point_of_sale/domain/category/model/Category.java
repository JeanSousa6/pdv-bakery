package io.github.js.point_of_sale.domain.category.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import io.github.js.point_of_sale.domain.product.model.Product;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tb_category")
public class Category
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false , length = 40)
    private String name;


    @OneToMany(mappedBy = "category" , cascade = CascadeType.ALL)
    private List<Product> products = new ArrayList<>();

    public Category(){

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

    public void addProduct(Product product){
        this.products.add(product);
    }

    @JsonIgnore
    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
