package com.store.store.Model.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder

@Entity(name = "invoiceItemEntity")
@Table(name = "invoice_items")
public class InvoiceItem extends BaseEntity{

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "price")
    private double price;

    @Transient
    @Column(name = "amount")
    private double amount;

    public double getAmount() {
        return (amount = quantity * price);
    }

    @ManyToOne
    @JoinColumn(name = "product_id", foreignKey = @ForeignKey(name = "fk_invoice_item_product"))
    private Product product;


    @ManyToOne
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;
}
