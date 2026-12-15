package com.repaso.controlleradvice;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

@DisplayName("Ejercicio 4: JSON ilegible y tipos incorrectos -> 400")
class Ejercicio4Test extends BaseWebTest {

    @Test
    @DisplayName("JSON mal formado -> 400 con ErrorResponse y mensaje fijo")
    void jsonMalFormado() throws Exception {
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"Monitor\", "))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value("El cuerpo de la petición no es válido"))
                .andExpect(jsonPath("$.path").value("/api/products"));
    }

    @Test
    @DisplayName("Tipo incorrecto en el JSON (price = \"caro\") -> mismo 400")
    void tipoIncorrectoEnJson() throws Exception {
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Monitor\",\"price\":\"caro\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("El cuerpo de la petición no es válido"));
    }

    @Test
    @DisplayName("GET /api/products/abc (id no numérico) -> 400 que nombra el parámetro 'id'")
    void idNoNumerico() throws Exception {
        mvc.perform(get("/api/products/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("El parámetro 'id' tiene un valor no válido"))
                .andExpect(jsonPath("$.path").value("/api/products/abc"));
    }

    @Test
    @DisplayName("?units=muchas -> 400 que nombra el parámetro 'units'")
    void unidadesNoNumericas() throws Exception {
        mvc.perform(post("/api/products/1/buy").param("units", "muchas"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("El parámetro 'units' tiene un valor no válido"));
    }
}
