
package com.example.solid.domain;

public class OrderItem {
	
	private final Product product;
	
	private final int quantity;

	public OrderItem(Product product, int quantity) {
		if (quantity <= 0)
			throw new IllegalArgumentException("quantity must be positive");
		this.product = product;
		this.quantity = quantity;
	}

	public Product product() {
		return product;
	}

	public int quantity() {
		return quantity;
	}

	public Money lineSubtotal() {
		return product.unitPrice().multiply(quantity);
	}

	public double lineWeightKg() {
		return product.weightKg() * quantity;
	}
}
