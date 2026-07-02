package com.onlineretail.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.onlineretail.entity.Product;
import com.onlineretail.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
	private ProductRepository productRepository;
	
	public Product saveProduct(Product product) {
		return productRepository.save(product);
	}
	
	public List<Product> getAllProducts(){
		return productRepository.findAll();
	}
	
	public Product getProductById(Long id) {
		return productRepository.findById(id).orElse(null);
	}
	
	public Product updateProduct(Long id,Product updatedProdcut) {
		Product product = productRepository.findById(id).orElse(null);
		if(product!=null) {
			product.setName(updatedProdcut.getName());
			product.setPrice(updatedProdcut.getPrice());
			product.setCategory(updatedProdcut.getCategory());
			
			return productRepository.save(product);
		}
		return null;
	}
	
	public void deleteProduct(Long id) {
		productRepository.deleteById(id);
	}
	
}
