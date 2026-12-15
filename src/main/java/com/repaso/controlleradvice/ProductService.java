package com.repaso.controlleradvice;

import java.util.Map;

import org.springframework.stereotype.Service;

/** Lanza excepciones propias. YA ESTÁ HECHO: no hay que tocarlo. */
@Service
public class ProductService {

    private final Map<Long, Product> products = Map.of(
            1L, new Product(1L, "Teclado", 5),
            2L, new Product(2L, "Ratón", 0));

    public Product findById(Long id) {
        Product product = products.get(id);
        if (product == null) {
            throw new ProductNotFoundException(id);
        }
        return product;
    }

    public void buy(Long id, int units) {
        Product product = findById(id);
        if (units > product.stock()) {
            throw new OutOfStockException(product.name(), product.stock());
        }
    }
}
