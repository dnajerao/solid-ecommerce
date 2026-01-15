
package com.example.solid.shipping;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.example.solid.domain.Money;
import com.example.solid.domain.Order;

public class WeightBasedShipping implements ShippingEstimator {
	
	private final BigDecimal pricePerKg;

	public WeightBasedShipping(BigDecimal pricePerKg) {
		this.pricePerKg = pricePerKg;
	}

	@Override
	public Money shippingFor(Order order) {
		
		//if(order.subtotal().asBigDecimal().compareTo(new BigDecimal(10000)) < 0) {
		//	throw new UnsupportedOperationException("Cannot process orders that subtotal is less than $10000");
		//}
		
		BigDecimal total = BigDecimal.valueOf(order.totalWeightKg()).multiply(pricePerKg);
		return new Money(total.setScale(2, RoundingMode.HALF_UP));
	}

	@Override
	public String method() {
		return "Weight Based";
	}
	
}
