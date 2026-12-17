package com.repaso.controlleradvice;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

@DisplayName("Ejercicio 3: errores de validación -> 400 con ErrorResponse")
class Ejercicio3Test extends BaseWebTest {

    @Test
    @DisplayName("Producto válido -> 201")
    void valido() throws Exception {
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Monitor\",\"price\":150.5}"))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("Nombre vacío y precio negativo -> 400 con un mensaje por campo")
    void variosErrores() throws Exception {
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"price\":-5}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").value("El nombre es obligatorio"))
                .andExpect(jsonPath("$.errors.price").value("El precio debe ser positivo"));
    }

    @Test
    @DisplayName("Solo se informa de los campos que fallan")
    void soloUnError() throws Exception {
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Monitor\",\"price\":0}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.price").isNotEmpty())
                .andExpect(jsonPath("$.errors.name").doesNotExist());
    }
}
