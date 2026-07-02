package com.onlineretail.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.onlineretail.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
