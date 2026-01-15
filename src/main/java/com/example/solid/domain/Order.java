
package com.example.solid.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
	
	private final String customerEmail;
	
	private final List<OrderItem> items = new ArrayList<>();
	
	private Money subtotal = Money.ZERO;

	public Order(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public String customerEmail() {
		return customerEmail;
	}

	public List<OrderItem> items() {
		return Collections.unmodifiableList(items);
	}

	public void addItem(OrderItem item) {
		items.add(item);
		subtotal = subtotal.add(item.lineSubtotal());
	}

	public Money subtotal() {
		return subtotal;
	}

	public double totalWeightKg() {
		return items.stream().mapToDouble(OrderItem::lineWeightKg).sum();
	}
}
