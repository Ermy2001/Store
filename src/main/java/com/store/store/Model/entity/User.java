package com.store.store.Model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "users")
public class User extends BaseEntity {
  @Pattern(regexp = "^[a-zA-Z\\s]{3,30}$", message = "Invalid Name")
  @Column(name = "name", nullable = false, unique = true, length = 50)
  private String username;

  @Column(name = "password", nullable = false)
  private String password;

  @Column(name = "email", unique = true, length = 100)
  private String email;

  @Column(name = "role_id")
  private Long roleId;

  @Column(name = "is_active")
  private boolean isActive;

  @Column(name = "is_email-verified")
  private boolean isEmailVerified;
  }