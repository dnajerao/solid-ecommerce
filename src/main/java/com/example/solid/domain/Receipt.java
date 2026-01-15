package com.example.solid.domain;

public class Receipt {
	
	public final Money subtotal;
	
	public final Money discount;
	
	public final Money shipping;
	
	public final Money tax;
	
	public final Money total;

	public Receipt(Money subtotal, Money discount, Money shipping, Money tax, Money total) {
		this.subtotal = subtotal;
		this.discount = discount;
		this.shipping = shipping;
		this.tax = tax;
		this.total = total;
	}

	@Override
	public String toString() {
		return "Receipt{subtotal=%s, discount=%s, shipping=%s, tax=%s, total=%s}".formatted(subtotal, discount,
				shipping, tax, total);
	}
	
}