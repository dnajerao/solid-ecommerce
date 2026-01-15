
package com.example.solid.pricing;

import com.example.solid.domain.Money;
import com.example.solid.domain.Order;

public class NoDiscount implements DiscountPolicy {
	
	@Override
	public Money discountFor(Order order) {
		return Money.ZERO;
	}

	@Override
	public String name() {
		return "No Discount";
	}
	
}
