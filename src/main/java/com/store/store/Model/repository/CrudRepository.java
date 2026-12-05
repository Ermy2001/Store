package com.store.store.Model.repository;

import com.store.store.Model.entity.BaseEntity;
import com.store.store.utils.JpaProvider;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;

import java.util.List;
import java.util.Map;

public class CrudRepository<T extends BaseEntity, I> implements AutoCloseable {

    private Class<T> clazz;
    private EntityManager entityManager;

    public CrudRepository(Class<T> clazz) {
        this.clazz = clazz;
        this.entityManager = JpaProvider.getJpa().getEntityManager();
    }

    public void save(T t) {
        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.persist(t);
        transaction.commit();
    }

    public T findById(I id) {
        T entity = entityManager.find(clazz, id);
        if (entity == null || entity.isDeleted()) {
            return null;
        }
        return entity;
    }

    public List<T> findAll() {
        String query = "select t from " + clazz.getSimpleName() + " t where t.isDeleted = false";
        return entityManager.createQuery(query, clazz).getResultList();
    }

    public List<T> findBy(String queryName, Map<String, Object> params) {
        Query query = entityManager.createNamedQuery(queryName, clazz);

        for (String key : params.keySet()) {
            query.setParameter(key, params.get(key));
        }
        return query.getResultList();
    }

    public void edit(T t) {
        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.merge(t);
        transaction.commit();
    }

    //  Hard Delete
    /*public void remove(I id) {
        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();

        T entity = entityManager.find(clazz, id);
        if (entity != null) {
            entityManager.remove(entity);
        }
        transaction.commit();
    }*/

    // Soft Delete (Logical Delete)
    public void softDelete(I id) {
        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        T entity = entityManager.find(clazz, id);
        if (entity != null) {
            entity.setDeleted(true);
        }
        transaction.commit();
    }

    @Override
    public void close() throws Exception {
        if (entityManager != null) {
            entityManager.close();
        }
    }
}