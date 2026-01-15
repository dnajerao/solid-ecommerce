
package com.example.solid.pricing;

import com.example.solid.domain.Money;
import com.example.solid.domain.Order;

public interface DiscountPolicy {
	
	Money discountFor(Order order);

	String name();
	
}
