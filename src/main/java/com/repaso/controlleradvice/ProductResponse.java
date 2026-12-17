package com.repaso.controlleradvice;

/** Producto tal y como lo devuelve la API. La entidad Product nunca sale del controller. */
public record ProductResponse(Long id, String name, double price, int stock) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(product.id(), product.name(), product.price(), product.stock());
    }
}
