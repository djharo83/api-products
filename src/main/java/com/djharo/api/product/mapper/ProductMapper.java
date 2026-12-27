package com.djharo.api.product.mapper;

import com.djharo.api.product.entities.ProductEntity; // Tu entidad de base de datos
import com.djharo.api.product.model.ProductDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", // Le dice a Spring que lo maneje como un componente inyectable
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE) // política de control de nulos en mi Mapper.)
        //Si algun valor llega a null en mi DTO MapStruct lo ignorará
public interface ProductMapper {

    @Mapping(target = "productId", source = "id")
    ProductDto toProductDto(ProductEntity productEntity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    ProductEntity toProductEntity(ProductDto productDto);

    List<ProductDto> toProductDtoList(List<ProductEntity> productsEntities);

    //Metodo para actualizar un producto
    /*
    * @MappingTarget. Esto le dice a MapStruct que no cree un objeto nuevo, sino que vuelque los datos del DTO sobre la entidad
    * que ya se encontró en la base de datos:
    * */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    void updateEntityFromDto(ProductDto dto, @MappingTarget ProductEntity entity);
}
