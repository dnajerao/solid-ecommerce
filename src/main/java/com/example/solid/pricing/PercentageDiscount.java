
package com.example.solid.pricing;

import java.math.BigDecimal;

import com.example.solid.domain.Money;
import com.example.solid.domain.Order;

public class PercentageDiscount implements DiscountPolicy {
	
	private final BigDecimal rate; // e.g., 0.10 for 10%

	public PercentageDiscount(BigDecimal rate) {
		this.rate = rate;
	}

	@Override
	public Money discountFor(Order order) {
		return order.subtotal().multiply(rate);
	}

	@Override
	public String name() {
		return "Percentage " + rate.multiply(BigDecimal.valueOf(100)) + "%";
	}
	
}
