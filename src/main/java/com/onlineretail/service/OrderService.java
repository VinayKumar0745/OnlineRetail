package com.onlineretail.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.onlineretail.dto.CheckoutRequest;
import com.onlineretail.entity.Cart;
import com.onlineretail.entity.Order;
import com.onlineretail.entity.OrderItem;
import com.onlineretail.repository.CartRepository;
import com.onlineretail.repository.OrderItemRepository;
import com.onlineretail.repository.OrderRepository;

@Service
public class OrderService {
	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private CartRepository cartRepository;

	@Autowired
	private OrderItemRepository orderItemRepository;

	public Order placeOrder(Order order) {
		order.setOrderDate(LocalDateTime.now());
		return orderRepository.save(order);
	}

	public List<Order> getAllOrders() {
		return orderRepository.findAll();
	}

	public Order getOrderById(Long id) {
		return orderRepository.findById(id).orElse(null);
	}

	public Order checkout(CheckoutRequest request) {

		List<Cart> cartItems = cartRepository.findByUserId(request.getUserId());

		if (cartItems.isEmpty()) {
			throw new RuntimeException("Cart is empty");
		}

		Order order = new Order();
		order.setOrderDate(LocalDateTime.now());

		order.setUser(cartItems.get(0).getUser());

		double total = 0;

		for (Cart cart : cartItems) {
			total += cart.getQuantity() * cart.getProduct().getPrice();
		}

		order.setTotalAmount(total);

		Order savedOrder = orderRepository.save(order);

		List<OrderItem> orderItems = new ArrayList<OrderItem>();

		for (Cart cart : cartItems) {

			OrderItem item = new OrderItem();

			item.setOrder(savedOrder);
			item.setProduct(cart.getProduct());
			item.setQuantity(cart.getQuantity());
			item.setPrice(cart.getProduct().getPrice());

			orderItems.add(orderItemRepository.save(item));
		}

		savedOrder.setOrderItems(orderItems);

		cartRepository.deleteByUserId(request.getUserId());

		return savedOrder;
	}
}
