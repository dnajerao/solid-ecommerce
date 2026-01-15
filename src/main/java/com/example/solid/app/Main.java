
package com.example.solid.app;

import com.example.solid.domain.Order;
import com.example.solid.domain.OrderItem;
import com.example.solid.domain.Product;
import com.example.solid.domain.Receipt;
import com.example.solid.repository.InMemoryInventoryRepository;
import com.example.solid.service.CheckoutService;

public class Main {

	public static void main(String[] args) {

		InMemoryInventoryRepository inventory = new InMemoryInventoryRepository().seed();

		Order order = new Order("customer@example.com");
		Product laptop = inventory.findBySku("LAP-001");
		Product mouse = inventory.findBySku("MOU-123");
		inventory.reserve(laptop.sku(), 1);
		inventory.reserve(mouse.sku(), 2);
		order.addItem(new OrderItem(laptop, 1));
		order.addItem(new OrderItem(mouse, 2));

		CheckoutService checkout = new CheckoutService();
		Receipt receipt = checkout.checkout(order);

		System.out.println(receipt);

	}

}