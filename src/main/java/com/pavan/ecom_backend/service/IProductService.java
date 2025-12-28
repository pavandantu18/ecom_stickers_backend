package com.pavan.ecom_backend.service;

import com.pavan.ecom_backend.dto.ProductDTO;
import com.pavan.ecom_backend.entity.Product;

import java.util.List;

public interface IProductService {
    List<ProductDTO> getProducts();
}
