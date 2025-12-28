package com.pavan.ecom_backend.service.impl;

import com.pavan.ecom_backend.dto.ProductDTO;
import com.pavan.ecom_backend.entity.Product;
import com.pavan.ecom_backend.repository.ProductRepository;
import com.pavan.ecom_backend.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<ProductDTO> getProducts() {
        List<Product> products = productRepository.findAll();
        List<ProductDTO> productDTOList = products.stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .toList();
        return productDTOList;
    }
}
