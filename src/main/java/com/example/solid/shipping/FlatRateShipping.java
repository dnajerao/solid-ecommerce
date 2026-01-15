
package com.example.solid.shipping;

import com.example.solid.domain.Money;
import com.example.solid.domain.Order;

public class FlatRateShipping implements ShippingEstimator {
	
	private final Money flat;

	public FlatRateShipping(Money flat) {
		this.flat = flat;
	}

	@Override
	public Money shippingFor(Order order) {
		return flat;
	}

	@Override
	public String method() {
		return "Flat Rate";
	}
	
}
