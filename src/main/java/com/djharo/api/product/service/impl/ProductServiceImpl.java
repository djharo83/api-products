package com.djharo.api.product.service.impl;

import com.djharo.api.product.mapper.ProductMapper;
import com.djharo.api.product.entities.ProductEntity;
import com.djharo.api.product.repository.ProductEntityRepository;
import com.djharo.api.product.model.ProductDto;
import com.djharo.api.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

    private final ProductEntityRepository productEntityRepository;

    private final ProductMapper productMapper;

    @Override
    public List<ProductDto> getAllProducts() {
        List<ProductEntity> productEntities = productEntityRepository.findAll();
        return productMapper.toProductDtoList(productEntities);
    }

    @Override
    @Transactional
    public ProductDto saveProduct(ProductDto productDto) {
        ProductEntity productEntity = productMapper.toProductEntity(productDto);
        ProductEntity productSaved = productEntityRepository.save(productEntity);
        return productMapper.toProductDto(productSaved);
    }

    @Override
    public Optional<ProductDto> getProductById(Integer id) {
        return productEntityRepository.findById(id)
                .map(productMapper::toProductDto);
    }

    @Override
    @Transactional
    public Optional<ProductDto> updateProduct(Integer id, ProductDto productDto) {

        return productEntityRepository.findById(id)
                .map(productFound -> {

                    // MapStruct hace todos los setters por mi en esta línea es necesario configurar política de control de nulos en el Mapper.
                    // Para no machacar los valores encontrados en el repo a null si alguna propiedad del Dto no viene informada es decir a null
                    productMapper.updateEntityFromDto(productDto, productFound);

                    ProductEntity productUpdate = productEntityRepository.save(productFound);

                    return productMapper.toProductDto(productUpdate);
                });
    }

    @Override
    @Transactional//No sería necesario al realizar el existsById antes del delete.
    public boolean deleteProduct(Integer id) {
        if (productEntityRepository.existsById(id)) {
            productEntityRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    @Transactional
    public void updateProductStock(Integer id, Integer quantity) {

        if (quantity == null || quantity == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad debe ser distinta de cero");
        }

        ProductEntity productFound = productEntityRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "El producto con ID " + id + " no existe"
                ));

        int newStock = productFound.getStock() + quantity; //quantity puede ser positivo (aumenta stock) o negativo (disminuye stock)

        if (newStock < 0) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Stock insuficiente. Disponible: " + productFound.getStock()
            );
        }

        productFound.setStock(newStock);
        productEntityRepository.save(productFound);
    }
}

