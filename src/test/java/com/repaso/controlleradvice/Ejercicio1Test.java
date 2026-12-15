package com.repaso.controlleradvice;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 1: ProductNotFoundException -> 404")
class Ejercicio1Test extends BaseWebTest {

    @Test
    @DisplayName("GET /api/products/1 sigue funcionando (200)")
    void existe() throws Exception {
        mvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Teclado"));
    }

    @Test
    @DisplayName("GET /api/products/99 -> 404 con el ErrorResponse completo")
    void noExiste() throws Exception {
        mvc.perform(get("/api/products/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Producto no encontrado con id 99"))
                .andExpect(jsonPath("$.path").value("/api/products/99"))
                .andExpect(jsonPath("$.timestamp").isNotEmpty());
    }
}
