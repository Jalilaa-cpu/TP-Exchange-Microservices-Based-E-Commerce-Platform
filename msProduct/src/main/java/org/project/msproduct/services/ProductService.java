package org.project.msproduct.services;

import org.project.msproduct.dto.ProductReq;
import org.project.msproduct.dto.ProductResp;

public interface ProductService {
    ProductResp getProductById(Long productId);
    ProductResp addProduct(ProductReq product);
    ProductResp updateProduct(ProductReq product);

}
