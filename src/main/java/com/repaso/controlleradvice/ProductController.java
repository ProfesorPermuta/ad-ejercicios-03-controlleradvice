package com.repaso.controlleradvice;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

/** Sin try/catch: lanza excepciones y deja que el advice las traduzca. YA ESTÁ HECHO. */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping("/{id}/buy")
    public Map<String, Integer> buy(@PathVariable Long id, @RequestParam int units) {
        service.buy(id, units);
        return Map.of("units", units);
    }

    @PostMapping
    public ResponseEntity<ProductDTO> create(@Valid @RequestBody ProductDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    // Provoca un error inesperado
    @GetMapping("/boom")
    public String boom() {
        throw new IllegalStateException("Fallo interno: la contraseña de la BD es 'secreta'");
    }
}
