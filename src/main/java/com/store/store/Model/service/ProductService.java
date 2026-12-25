package com.store.store.Model.service;

import com.store.store.Model.entity.Product;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class ProductService {

    public Product save(Product product) {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            return service.save(product);
        }
    }

    public Product update(Product product) {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            return service.update(product);
        }
    }

    public Product findById(Long id) {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            return service.findById(id);
        }
    }

    public List<Product> findAll() {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            return service.findAll();
        }
    }

    public List<Product> findByName(String name) {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            Map<String, Object> params = new HashMap<>();
            params.put("name", name);
            return service.findBy("Product.findByName", params);
        }
    }

    public List<Product> findByCategoryId(Long categoryId) {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            Map<String, Object> params = new HashMap<>();
            params.put("categoryId", categoryId);
            return service.findBy("Product.findByCategoryId", params);
        }
    }

    public List<Product> findActive(boolean isActive) {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            Map<String, Object> params = new HashMap<>();
            params.put("isActive", isActive);
            return service.findBy("Product.findByIsActive", params);
        }
    }

    public void delete(Long id) {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            service.delete(id);
        }
    }
}