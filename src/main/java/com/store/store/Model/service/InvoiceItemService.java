package com.store.store.Model.service;

import com.store.store.Model.entity.InvoiceItem;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class InvoiceItemService {

    public InvoiceItem save(InvoiceItem item) {
        try (CrudService<InvoiceItem> service = new CrudService<>(InvoiceItem.class)) {
            return service.save(item);
        }
    }

    public InvoiceItem update(InvoiceItem item) {
        try (CrudService<InvoiceItem> service = new CrudService<>(InvoiceItem.class)) {
            return service.update(item);
        }
    }

    public InvoiceItem findById(Long id) {
        try (CrudService<InvoiceItem> service = new CrudService<>(InvoiceItem.class)) {
            return service.findById(id);
        }
    }

    public List<InvoiceItem> findAll() {
        try (CrudService<InvoiceItem> service = new CrudService<>(InvoiceItem.class)) {
            return service.findAll();
        }
    }

    public List<InvoiceItem> findByInvoiceId(Long invoiceId) {
        try (CrudService<InvoiceItem> service = new CrudService<>(InvoiceItem.class)) {
            return service.findAll().stream()
                    .filter(item -> item.getInvoice() != null
                            && invoiceId.equals(item.getInvoice().getId()))
                    .toList();
        }
    }

    public List<InvoiceItem> findByProductId(Long productId) {
        try (CrudService<InvoiceItem> service = new CrudService<>(InvoiceItem.class)) {
            return service.findAll().stream()
                    .filter(item -> item.getProduct() != null
                            && productId.equals(item.getProduct().getId()))
                    .toList();
        }
    }

    public void delete(Long id) {
        try (CrudService<InvoiceItem> service = new CrudService<>(InvoiceItem.class)) {
            service.delete(id);
        }
    }
}