package com.store.store.Controller.servlet;

import com.store.store.Model.entity.Product;
import com.store.store.Model.service.CrudService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * مسیرها:
 *   GET  /products                  → لیست
 *   GET  /products?action=form      → فرم جدید
 *   GET  /products?action=form&id=1 → فرم ویرایش
 *   GET  /products?action=delete&id=1 → حذف
 *   POST /products                  → ذخیره (جدید یا ویرایش)
 */
@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try (CrudService<Product> service = new CrudService<>(Product.class)) {

            if ("form".equals(action)) {
                showForm(request, response, service);
                return;
            }

            if ("delete".equals(action)) {
                service.delete(Long.parseLong(request.getParameter("id")));
                response.sendRedirect(request.getContextPath() + "/products");
                return;
            }

            List<Product> products = service.findAll();
            request.setAttribute("products", products);
            request.getRequestDispatcher("/WEB-INF/product-list.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/product-list.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String id = request.getParameter("id");

        try (CrudService<Product> service = new CrudService<>(Product.class)) {

            Product product;
            if (id == null || id.isBlank()) {
                product = new Product();
            } else {
                product = service.findById(Long.parseLong(id));
                if (product == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
            }

            product.setName(request.getParameter("name"));

            String price = request.getParameter("price");
            product.setPrice(price == null || price.isBlank() ? null : new BigDecimal(price));

            String stock = request.getParameter("stock");
            product.setStock(stock == null || stock.isBlank() ? null : Integer.parseInt(stock));

            String categoryId = request.getParameter("categoryId");
            product.setCategoryId(categoryId == null || categoryId.isBlank() ? null : Long.parseLong(categoryId));

            product.setActive("true".equals(request.getParameter("isActive")));

            if (product.getId() == null) {
                service.save(product);
            } else {
                service.update(product);
            }

            response.sendRedirect(request.getContextPath() + "/products");

        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/product-list.jsp").forward(request, response);
        }
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response, CrudService<Product> service)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        if (id != null && !id.isBlank()) {
            Product product = service.findById(Long.parseLong(id));
            if (product == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            request.setAttribute("product", product);
        }

        request.getRequestDispatcher("/WEB-INF/product-form.jsp").forward(request, response);
    }
}