
package com.example.solid.domain;

public class Product {
	
	private final String sku;
	
	private final String name;
	
	private final Money unitPrice;
	
	private final double weightKg;

	public Product(String sku, String name, Money unitPrice, double weightKg) {
		this.sku = sku;
		this.name = name;
		this.unitPrice = unitPrice;
		this.weightKg = weightKg;
	}

	public String sku() {
		return sku;
	}

	public String name() {
		return name;
	}

	public Money unitPrice() {
		return unitPrice;
	}

	public double weightKg() {
		return weightKg;
	}
}
