package com.repaso.controlleradvice;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

/** Lanza excepciones propias. YA ESTÁ HECHO: no hay que tocarlo. */
@Service
public class ProductService {

    private final Map<Long, Product> products = new ConcurrentHashMap<>(Map.of(
            1L, new Product(1L, "Teclado", 45.0, 5),
            2L, new Product(2L, "Ratón", 20.0, 0)));
    private final AtomicLong nextId = new AtomicLong(3);

    public Product create(ProductRequest request) {
        Product product = new Product(nextId.getAndIncrement(), request.name(), request.price(), 0);
        products.put(product.id(), product);
        return product;
    }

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
