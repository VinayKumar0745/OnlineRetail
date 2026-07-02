package com.onlineretail.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.onlineretail.entity.Cart;
import com.onlineretail.repository.CartRepository;

@Service
public class CartService {
	
	@Autowired
	private CartRepository cartRepository;
	
	public Cart addToCart(Cart cart) {
		return cartRepository.save(cart);
	}
	
	public List<Cart> getAllCartItems(){
		return cartRepository.findAll();
	}
	
	public void deleteCartItem(Long id) {
		cartRepository.deleteById(id);
	}
	
	public List<Cart> getCartByUser(Long userId) {
	    return cartRepository.findByUserId(userId);
	}
	
	public Cart updateCart(Long id,Cart updatedCart) {
		Cart cart = cartRepository.findById(id).orElse(null);
		
		if(cart!=null) {
			cart.setQuantity(updatedCart.getQuantity());
			return cartRepository.save(cart);
		}
		return null;	
	}
	
}
