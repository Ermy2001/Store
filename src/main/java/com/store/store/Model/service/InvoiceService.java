package com.store.store.Model.service;

import com.store.store.Model.entity.Invoice;
import com.store.store.Model.entity.InvoiceItem;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class InvoiceService {

    public Invoice save(Invoice invoice) {
        // قبل از ذخیره، رابطه‌ی هر آیتم را با این فاکتور ست کن
        if (invoice.getItemList() != null) {
            for (InvoiceItem item : invoice.getItemList()) {
                item.setInvoice(invoice);
            }
        }
        try (CrudService<Invoice> service = new CrudService<>(Invoice.class)) {
            return service.save(invoice);
        }
    }

    public Invoice update(Invoice invoice) {
        if (invoice.getItemList() != null) {
            for (InvoiceItem item : invoice.getItemList()) {
                item.setInvoice(invoice);
            }
        }
        try (CrudService<Invoice> service = new CrudService<>(Invoice.class)) {
            return service.update(invoice);
        }
    }

    public Invoice findById(Long id) {
        try (CrudService<Invoice> service = new CrudService<>(Invoice.class)) {
            return service.findById(id);
        }
    }

    public List<Invoice> findAll() {
        try (CrudService<Invoice> service = new CrudService<>(Invoice.class)) {
            return service.findAll();
        }
    }

    public List<Invoice> findBySerial(String serial) {
        try (CrudService<Invoice> service = new CrudService<>(Invoice.class)) {
            return service.findAll().stream()
                    .filter(inv -> serial.equals(inv.getSerial()))
                    .toList();
        }
    }

    public List<Invoice> findByCustomer(String customer) {
        try (CrudService<Invoice> service = new CrudService<>(Invoice.class)) {
            return service.findAll().stream()
                    .filter(inv -> customer.equals(inv.getCustomer()))
                    .toList();
        }
    }

    public void delete(Long id) {
        try (CrudService<Invoice> service = new CrudService<>(Invoice.class)) {
            service.delete(id);
        }
    }
}