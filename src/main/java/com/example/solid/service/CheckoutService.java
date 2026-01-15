
package com.example.solid.service;

import java.math.BigDecimal;

import com.example.solid.domain.Money;
import com.example.solid.domain.Order;
import com.example.solid.domain.Receipt;

public class CheckoutService {

	public CheckoutService() {
	}

	public Receipt checkout(Order order) {

		Money subtotal = order.subtotal();
		Money discount = Money.ZERO;
		Money net = subtotal.subtract(discount);
		Money shipping = this.calculateShipping(order);
		Money taxableBase = net.add(shipping);
		Money tax = this.calculateTax(subtotal);
		Money total = taxableBase.add(tax);

		this.charge(order.customerEmail(), total);

		String summary = """
				Subtotal: %s
				Discount (%s): -%s
				Shipping (%s): %s
				Tax (%s): %s
				---------------------
				TOTAL: %s
				""".formatted(subtotal, "IVA", discount, "Weight", shipping, "MX", tax, total);

		send(order.customerEmail(), "Your Order Receipt", summary);

		return new Receipt(subtotal, discount, shipping, tax, total);

	}

	private Money calculateTax(Money total) {

		return total.multiply(new BigDecimal(0.16));

	}

	private Money calculateShipping(Order order) {

		if (order.totalWeightKg() > 1)
			return new Money(new BigDecimal(200));

		return new Money(new BigDecimal(120));

	}

	public void send(String to, String subject, String body) {
		System.out.println("[Email] to " + to + " | " + subject + " | " + body);
	}

	public void charge(String customerEmail, Money amount) {
		System.out.println("[Stripe] Charged " + customerEmail + " " + amount);
	}

}
