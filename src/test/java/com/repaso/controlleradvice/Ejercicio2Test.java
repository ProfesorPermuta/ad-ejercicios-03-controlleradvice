package com.repaso.controlleradvice;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 2: OutOfStockException -> 409")
class Ejercicio2Test extends BaseWebTest {

    @Test
    @DisplayName("Comprar 3 unidades de un producto con stock 5 -> 200")
    void hayStock() throws Exception {
        mvc.perform(post("/api/products/1/buy").param("units", "3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.units").value(3));
    }

    @Test
    @DisplayName("Comprar más unidades que el stock -> 409 con el ErrorResponse")
    void sinStock() throws Exception {
        mvc.perform(post("/api/products/1/buy").param("units", "10"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.error").value("Conflict"))
                .andExpect(jsonPath("$.message").value(Matchers.containsString("Stock insuficiente")))
                .andExpect(jsonPath("$.path").value("/api/products/1/buy"));
    }

    @Test
    @DisplayName("Producto sin stock (ratón) -> 409")
    void productoAgotado() throws Exception {
        mvc.perform(post("/api/products/2/buy").param("units", "1"))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("Comprar un producto que no existe sigue dando 404 (requiere el Ejercicio 1)")
    void noExiste() throws Exception {
        mvc.perform(post("/api/products/99/buy").param("units", "1"))
                .andExpect(status().isNotFound());
    }
}
