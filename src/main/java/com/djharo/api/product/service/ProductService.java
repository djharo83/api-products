package com.djharo.api.product.service;

import com.djharo.api.product.model.ProductDto;
import java.util.List;
import java.util.Optional;

public interface ProductService {

    List<ProductDto> getAllProducts();

    ProductDto saveProduct(ProductDto productDto);

    Optional<ProductDto> getProductById(Integer id);

    Optional<ProductDto> updateProduct(Integer id, ProductDto productDto);

    boolean deleteProduct(Integer id);

    void updateProductStock(Integer id, Integer quntity);
}
