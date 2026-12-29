package com.djharo.api.product.controller;

import com.djharo.api.product.model.ProductDto;
import com.djharo.api.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "Controlador para realizar operaciones CRUD sobre los productos informáticos")
public class ProductController {

    private final ProductService productService;

    // 1. OBTENER TODOS LOS PRODUCTOS (GET)
    @GetMapping
    @Operation(summary = "Obtener todos los productos", description = "Recupera una lista completa con todos los productos registrados en el sistema.")
    @ApiResponse(responseCode = "200", description = "Lista de productos recuperada con éxito")
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // 2. OBTENER UN PRODUCTO POR ID (GET)
    @GetMapping("/{id}")
    @Operation(summary = "Buscar un producto por ID", description = "Proporciona un ID numérico para obtener los detalles de un producto específico.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto encontrado correctamente"),
            @ApiResponse(responseCode = "404", description = "El producto con el ID especificado no existe")
    })
    public ResponseEntity<ProductDto> getProductById(@PathVariable Integer id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. CREAR UN NUEVO PRODUCTO (POST)
    @PostMapping
    @Operation(summary = "Registrar un nuevo producto", description = "Crea un producto en la base de datos. La fecha de creación se genera automáticamente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Producto creado de forma exitosa"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos o faltantes")
    })
    public ResponseEntity<ProductDto> saveProduct(@Valid @RequestBody ProductDto productDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.saveProduct(productDto));
    }

    // 4. ACTUALIZAR UN PRODUCTO EXISTENTE (PUT)
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un producto", description = "Modifica los datos de un producto existente localizándolo mediante su ID. La fecha de actualización cambia automáticamente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto actualizado con éxito"),
            @ApiResponse(responseCode = "400", description = "Datos provistos erróneos"),
            @ApiResponse(responseCode = "404", description = "No se encontró ningún producto con el ID indicado")
    })
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Integer id, @Valid @RequestBody ProductDto updateProductDto) {
        return productService.updateProduct(id, updateProductDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. ELIMINAR UN PRODUCTO (DELETE)
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un producto por ID", description = "Borra físicamente un producto del inventario usando su ID único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Producto eliminado con éxito (sin contenido en la respuesta)"),
            @ApiResponse(responseCode = "404", description = "El ID proporcionado no coincide con ningún producto")
    })
    public ResponseEntity<Void> deleteProduct(@PathVariable Integer id) {
        if(productService.deleteProduct(id)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // 5. ACTULIZAR EL STOCK DE UN PRODUCTO (UDATE)
    @Operation(summary = "Actualizar el stock de un producto", description = "Reduce el stock de un producto existente cuando se raliza un pedido o aumenta el stock si se cancela un pedido.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Producto actualizado con éxito"),
            @ApiResponse(responseCode = "400", description = "Datos provistos erróneos"),
            @ApiResponse(responseCode = "404", description = "No se encontró ningún producto con el ID indicado")
    })
    @PatchMapping("/{id}/update-stock")
    public ResponseEntity<Void> updateProductStock(
            @PathVariable Integer id,
            @RequestParam Integer quantity) {

        productService.updateProductStock(id, quantity);
        return ResponseEntity.noContent().build(); // Devuelve 204 No Content si todo va bien
    }
}