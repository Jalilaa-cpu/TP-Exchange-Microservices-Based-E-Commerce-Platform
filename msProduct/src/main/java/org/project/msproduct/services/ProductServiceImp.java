package org.project.msproduct.services;

import jakarta.persistence.EntityNotFoundException;
import org.project.msproduct.dto.ProductReq;
import org.project.msproduct.dto.ProductResp;
import org.project.msproduct.entities.Product;
import org.project.msproduct.mappers.ProductMapper;
import org.project.msproduct.repositories.ProductRep;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductServiceImp implements ProductService {
    final ProductRep productRep;
    final ProductMapper productMapper;

    public ProductServiceImp(ProductRep productRep, ProductMapper productMapper) {
        this.productRep = productRep;
        this.productMapper = productMapper;
    }

    @Override
    public ProductResp getProductById(Long productId) {
        Optional<Product> productOptional = productRep.findById(productId);
        if (productOptional.isPresent()) {
            Product product = productOptional.get();
            return productMapper.toResp(product);
        }else {
            throw new EntityNotFoundException("Product not found");
        }
    }

    @Override
    public ProductResp addProduct(ProductReq product) {
        Product p = productMapper.toEntity(product);
        Product addedProduct = productRep.save(p);
        return productMapper.toResp(addedProduct);
    }

    @Override
    public ProductResp updateProduct(ProductReq product) {
        return null;
    }

}
