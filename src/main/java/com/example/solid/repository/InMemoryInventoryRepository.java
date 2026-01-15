
package com.example.solid.repository;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import com.example.solid.domain.Money;
import com.example.solid.domain.Product;

public class InMemoryInventoryRepository implements InventoryRepository {
	
	private final Map<String, Product> catalog = new HashMap<>();
	
	private final Map<String, Integer> stock = new HashMap<>();

	public InMemoryInventoryRepository seed() {
		Product laptop = new Product("LAP-001", "Laptop Pro 14", new Money(new BigDecimal(15000.00)), 1.6);
		Product mouse = new Product("MOU-123", "Wireless Mouse", new Money(new BigDecimal(499.90)), 0.1);
		Product keyboard = new Product("KEY-123", "Wireless Keyboard", new Money(new BigDecimal(899.00)), 0.5);
		
		catalog.put(laptop.sku(), laptop);
		catalog.put(mouse.sku(), mouse);
		catalog.put(keyboard.sku(), keyboard);
		
		stock.put(laptop.sku(), 5);
		stock.put(mouse.sku(), 50);
		stock.put(keyboard.sku(), 10);
		
		return this;
	}

	@Override
	public Product findBySku(String sku) {
		return catalog.get(sku);
	}

	@Override
	public boolean reserve(String sku, int qty) {
		int available = stock.getOrDefault(sku, 0);
		if (available >= qty) {
			stock.put(sku, available - qty);
			return true;
		}
		return false;
	}
	
}
