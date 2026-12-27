package com.djharo.api.product.controller;

import com.djharo.api.product.model.ProductDto;
import com.djharo.api.product.service.ProductService;
import com.djharo.api.product.utils.JsonUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService; // Simulamos el comportamiento del servicio

    private ProductDto productDto;

    @BeforeEach
    void setUp() {
        // Inicializamos un DTO de prueba antes de cada test
        productDto = new ProductDto();
        productDto.setNombre("Teclado Mecánico RGB");
        productDto.setMarca("Corsair");
        productDto.setCategoria("Periféricos");
        productDto.setPrecio(new BigDecimal("89.99"));
        productDto.setStock(45);
    }

    @Test
    @DisplayName("GET /api/productos - Debe retornar la lista de productos con estado 200 OK")
    void getAllProducts_ShouldReturnList() throws Exception {
        // Given (Dado un comportamiento simulado)
        when(productService.getAllProducts()).thenReturn(List.of(productDto));

        // When & Then (Cuando se hace la petición, entonces se valida)
        mockMvc.perform(get("/productos")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Teclado Mecánico RGB"))
                .andExpect(jsonPath("$[0].marca").value("Corsair"));
    }

    @Test
    @DisplayName("GET /api/productos/{id} - Debe retornar el producto cuando existe")
    void getProductById_WhenProductExists_ShouldReturnProduct() throws Exception {
        // Given
        when(productService.getProductById(1)).thenReturn(Optional.of(productDto));

        // When & Then
        mockMvc.perform(get("/productos/{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Teclado Mecánico RGB"));
    }

    @Test
    @DisplayName("GET /api/productos/{id} - Debe retornar 404 si el producto no existe")
    void getProductById_WhenProductDoesNotExist_ShouldReturn404() throws Exception {
        // Given
        when(productService.getProductById(99)).thenReturn(Optional.empty());

        // When & Then
        mockMvc.perform(get("/api/productos/{id}", 99)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/productos - Debe registrar un producto y retornar 201 Created")
    void saveProduct_WithValidData_ShouldReturn201() throws Exception {
        // Given
        when(productService.saveProduct(any(ProductDto.class))).thenReturn(productDto);

        // When & Then
        mockMvc.perform(post("/productos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonUtils.asJsonString(productDto))) // Convertimos el objeto a JSON String
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Teclado Mecánico RGB"));
    }

    @Test
    @DisplayName("POST /api/productos - Debe retornar 400 Bad Request si fallan las validaciones de Jakarta")
    void saveProduct_WithInvalidData_ShouldReturn400() throws Exception {
        // Creamos un DTO inválido (nombre vacío) para disparar @Valid
        ProductDto invalidDto = new ProductDto();
        invalidDto.setNombre("");

        // When & Then
        mockMvc.perform(post("/productos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonUtils.asJsonString(invalidDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PUT /api/productos/{id} - Debe actualizar y retornar 200 OK")
    void updateProduct_WhenExists_ShouldReturn200() throws Exception {
        // Given
        when(productService.updateProduct(eq(1), any(ProductDto.class))).thenReturn(Optional.of(productDto));

        // When & Then
        mockMvc.perform(put("/productos/{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonUtils.asJsonString(productDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Teclado Mecánico RGB"));
    }

    @Test
    @DisplayName("DELETE /api/productos/{id} - Debe retornar 204 No Content si se elimina con éxito")
    void deleteProduct_WhenExists_ShouldReturn204() throws Exception {
        // Given
        when(productService.deleteProduct(1)).thenReturn(true);

        // When & Then
        mockMvc.perform(delete("/productos/{id}", 1))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("DELETE /api/productos/{id} - Debe retornar 404 Not Found si no se encuentra el producto")
    void deleteProduct_WhenNotFound_ShouldReturn404() throws Exception {
        // Given
        when(productService.deleteProduct(1)).thenReturn(false);

        // When & Then
        mockMvc.perform(delete("/productos/{id}", 1))
                .andExpect(status().isNotFound());
    }
}