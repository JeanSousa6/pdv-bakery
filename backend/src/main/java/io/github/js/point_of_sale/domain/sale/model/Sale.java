package io.github.js.point_of_sale.domain.sale.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Entity
@Table(name = "tb_sales")
public class Sale {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "date_register" , nullable = false)
    private LocalDateTime dateTime = LocalDateTime.now();

    @Column(name = "total_amount")
    private BigDecimal totalAmount;

    @Column(name = "payment_method")
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;


    @OneToMany(mappedBy = "sale" , cascade = CascadeType.ALL)
    private List<SaleItem>  items;

   public Sale(){
   }

    public Sale(LocalDateTime dateTime, BigDecimal totalAmount, PaymentMethod paymentMethod, List<SaleItem> items) {
        this.dateTime = dateTime;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.items = items;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<SaleItem> getItems() {
        return items;
    }

    public void setItems(List<SaleItem> items) {
        this.items = items;
    }


    /* altmode - using prepersist jakarta todo LocalDatime.now() with setter */

}
