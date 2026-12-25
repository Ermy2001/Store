package com.store.store.Controller.api;

import com.store.store.Model.entity.Product;
import com.store.store.Model.service.ProductService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
public class ProductApi {

    @Inject
    private ProductService productService;

    // GET /api/products
    @GET
    public Response findAll() {
        List<Product> products = productService.findAll();
        log.info("findAll called, size={}", products.size());
        return Response.ok(products).build();
    }

    // GET /api/products/1
    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        Product product = productService.findById(id);
        if (product == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(product).build();
    }

    // POST /api/products
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response create(Product product) {
        if (product == null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        Product saved = productService.save(product);
        return Response.status(Response.Status.CREATED).entity(saved).build();
    }

    // PUT /api/products/1
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Product product) {
        Product existing = productService.findById(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        product.setId(id);
        Product updated = productService.update(product);
        return Response.ok(updated).build();
    }

    // DELETE /api/products/1
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        if (productService.findById(id) == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        productService.delete(id);
        return Response.noContent().build();
    }
}