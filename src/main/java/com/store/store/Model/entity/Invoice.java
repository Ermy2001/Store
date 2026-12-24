package com.store.store.Model.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder

@Entity(name = "invoiceEntity")
@Table(name = "invoices")
public class Invoice extends BaseEntity {

    @Column(name = "serial", unique = true)
    private String serial;

    @Column(name = "customer")
    private String customer;

    @Column(name = "total_amount")
    private double totalAmount;

    @Column(name = "discount")
    private double discount;

    @Column(name = "pure_amout")
    private double pureAmount;

    public double getTotalAmount() {
        itemList.forEach(item -> totalAmount += item.getAmount());
        return totalAmount;
    }

    public double getPureAmount() {
        return (totalAmount - discount);
    }


    @OneToMany(mappedBy = "invoice",cascade = CascadeType.PERSIST, fetch = FetchType.EAGER)
    private List<InvoiceItem> itemList;

    public void addItem(InvoiceItem item){
        if(itemList == null) {
            itemList = new ArrayList<>();
        }
        itemList.add(item);
    }
}
