package com.store.store.Model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "product")
@NamedQueries({
        @NamedQuery(name = "Product.findByName",
                query = "SELECT p FROM Product p WHERE p.name = :name AND p.isDeleted = false"),

        @NamedQuery(name = "Product.findById",
                query = "SELECT p FROM Product p WHERE p.id = :id AND p.isDeleted = false"),

        @NamedQuery(name = "Product.findByCategoryId",
                query = "SELECT p FROM Product p WHERE p.categoryId = :categoryId AND p.isDeleted = false"),

        @NamedQuery(name = "Product.findByIsActive",
                query = "SELECT p FROM Product p WHERE p.isActive = :isActive AND p.isDeleted = false")
})
public class Product extends BaseEntity {

  @Column(name = "name", nullable = false, length = 200)
  private String name;

  @Column(name = "price", nullable = false, precision = 10, scale = 2)
  private BigDecimal price;

  @Column(name = "stock", nullable = false)
  private Integer stock;

  @Column(name = "category_id")
  private Long categoryId;

  @Column(name = "is_active")
  private boolean isActive;


}