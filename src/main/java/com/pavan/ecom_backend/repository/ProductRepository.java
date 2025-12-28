package com.pavan.ecom_backend.repository;

import com.pavan.ecom_backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Optional
public interface ProductRepository extends JpaRepository<Product,Long> {
}
