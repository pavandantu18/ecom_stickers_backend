package com.pavan.ecom_backend.controllers;

import com.pavan.ecom_backend.dto.ProductDTO;
import com.pavan.ecom_backend.entity.Product;
import com.pavan.ecom_backend.repository.ProductRepository;
import com.pavan.ecom_backend.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
//@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private final IProductService iProductService;

    @GetMapping
    public List<ProductDTO> getProducts(){
        List<ProductDTO> productList = iProductService.getProducts();
        return productList;
    }
}

