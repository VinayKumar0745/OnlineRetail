package com.onlineretail.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.onlineretail.entity.Cart;
import com.onlineretail.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {
	@Autowired
	private CartService cartService;
	
	@PostMapping
	public Cart addToCart(@RequestBody Cart cart) {
		return cartService.addToCart(cart);
	}
	
	@GetMapping
	public List<Cart> getAllCartItems(){
		return cartService.getAllCartItems();
	}
	
	@DeleteMapping("/{id}")
	public String deleteCartItems(@PathVariable Long id) {
		cartService.deleteCartItem(id);
		return "Cart item deleted successfully";
	}
	
	@PutMapping("/{id}")
	public Cart updateCart(@PathVariable Long id,@RequestBody Cart cart) {
		return cartService.updateCart(id, cart);
	}
	
	@GetMapping("/user/{id}")
	public List<Cart> getCartByUser(@PathVariable Long id) {
	    return cartService.getCartByUser(id);
	}
	
	
}
