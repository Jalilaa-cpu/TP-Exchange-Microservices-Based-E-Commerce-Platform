package org.project.msproduct.web;

import org.project.msproduct.dto.ProductReq;
import org.project.msproduct.dto.ProductResp;
import org.project.msproduct.services.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ProductResp getProduct(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PostMapping("/add")
    public ProductResp addProduct(@RequestBody ProductReq productReq) {
        return productService.addProduct(productReq);
    }


}
