package com.djharo.api.product.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Modelo de datos para la transferencia de información de un producto")
public class ProductDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "ID único generado automáticamente", example = "1") //Para que no se muestre en la documentación de Swagger, ya que es un campo interno generado automáticamente por la base de datos.
    private Integer productId;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Schema(description = "Nombre comercial del producto informático", example = "Teclado Mecánico RGB", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombre;

    @NotBlank(message = "La marca no puede estar vacía")
    @Schema(description = "Marca del fabricante del producto", example = "Corsair", requiredMode = Schema.RequiredMode.REQUIRED)
    private String marca;

    @Schema(description = "Categoría o sección a la que pertenece el artículo", example = "Periféricos")
    private String categoria;

    @NotNull(message = "El precio es obligatorio")
    @PositiveOrZero(message = "El precio debe ser igual o mayor a cero")
    @Schema(description = "Precio de venta al público en euros", example = "89.99", minimum = "0", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal precio;

    @NotNull(message = "El stock es obligatorio")
    @PositiveOrZero(message = "El stock no puede ser negativo")
    @Schema(description = "Cantidad disponible de unidades en el inventario", example = "45", minimum = "0", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer stock;
}
