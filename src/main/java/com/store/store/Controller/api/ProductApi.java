package com.store.store.Controller.api;

import com.store.store.Model.entity.Product;
import com.store.store.Model.service.CrudService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.util.List;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
public class ProductApi {

    // GET /api/products
    @GET
    public Response findAll() {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            List<Product> products = service.findAll();
            return Response.ok().entity(products).build();
        }
    }

    // GET /api/products/1
    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            Product product = service.findById(id);

            if (product == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }

            return Response.ok().entity(product).build();
        }
    }

    // POST /api/products
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response create(Product product) {
        if (product == null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }

        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            service.save(product);
            return Response.status(Response.Status.CREATED).entity(product).build();
        }
    }

    // PUT /api/products/1
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Product product) {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            Product existing = service.findById(id);
            if (existing == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }

            product.setId(id);
            service.update(product);
            return Response.ok().entity(product).build();
        }
    }

    // DELETE /api/products/1
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        try (CrudService<Product> service = new CrudService<>(Product.class)) {
            if (service.findById(id) == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }

            service.delete(id);
            return Response.noContent().build();
        }
    }
}
