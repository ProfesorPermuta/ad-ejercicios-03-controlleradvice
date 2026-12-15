package com.repaso.controlleradvice;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

@DisplayName("Ejercicio 5: handler genérico (Exception) -> 500")
class Ejercicio5Test extends BaseWebTest {

    @Test
    @DisplayName("Un error inesperado -> 500 con un mensaje neutro")
    void error500() throws Exception {
        mvc.perform(get("/api/products/boom"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.error").value("Internal Server Error"))
                .andExpect(jsonPath("$.message").value("Error interno del servidor"))
                .andExpect(jsonPath("$.path").value("/api/products/boom"));
    }

    @Test
    @DisplayName("No se filtra el detalle interno de la excepción al cliente")
    void noFiltraDetalles() throws Exception {
        mvc.perform(get("/api/products/boom"))
                .andExpect(content().string(Matchers.not(Matchers.containsString("secreta"))))
                .andExpect(content().string(Matchers.not(Matchers.containsString("contraseña"))));
    }

    @Test
    @DisplayName("El genérico NO pisa a los específicos: sigue habiendo 404, 409 y 400")
    void losEspecificosGanan() throws Exception {
        mvc.perform(get("/api/products/99")).andExpect(status().isNotFound());
        mvc.perform(post("/api/products/1/buy").param("units", "99")).andExpect(status().isConflict());
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"price\":1}"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/api/products/abc")).andExpect(status().isBadRequest());
    }
}
