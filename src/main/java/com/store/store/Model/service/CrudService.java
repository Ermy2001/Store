package com.store.store.Model.service;

import com.store.store.Model.entity.BaseEntity;
import com.store.store.Model.repository.CrudRepository;

import java.util.List;
import java.util.Map;


public class CrudService<T extends BaseEntity> implements AutoCloseable {

    private final CrudRepository<T, Long> repository;

    public CrudService(Class<T> clazz) {
        this.repository = new CrudRepository<>(clazz);
    }

    public T save(T entity) {
        repository.save(entity);
        return entity;
    }

    public T update(T entity) {
        repository.edit(entity);
        return entity;
    }

    public T findById(Long id) {
        return repository.findById(id);
    }

    public List<T> findAll() {
        return repository.findAll();
    }

    public List<T> findBy(String queryName, Map<String, Object> params) {
        return repository.findBy(queryName, params);
    }

    public void delete(Long id) {
        repository.softDelete(id);
    }

    @Override
    public void close() {
        try {
            repository.close();
        } catch (Exception e) {
            throw new IllegalStateException("close failed", e);
        }
    }
}