package com.orderservice. service;

import com.orderservice.model.0rder;
import com. orderservice.repository.OrderRepository;
import org. springframework. beans. factory. annotatìon.Autowired;

import org-springframework. stereotype. Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService{


@Autowired
private OrderRepository orderRepository;

		public Order createOrder (Order order) {
			return orderRepository.save (order) ;
		}

		public List<order> getAl1Orders () {
			return orderfepository.findA1l(0;
		}
		public Optional<Order> getOrderById (Long id) {
			return orderRepository.findById (id) ;
		}
		public Order updateOrder (Long id, Order updatedOrder) {
			return orderRepository.findBy Id (id) . map(order -> {
				order.setProductllame(updatedDrder.getProductName()) ;
				order.setQuantity(updatedOrder- getQuatity());
				order.setPrice (updatedOrder-getPrice());
				return orderRepository. save (order);
			})-orElseThrow() -> new RuntimeException ("Order not found with id " + id));
		}
		public void deleteOrder (Long id) {
		orderReposi tory. deleteBy1d (id) ;
	}
}