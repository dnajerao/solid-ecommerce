
package com.example.solid.shipping;

import com.example.solid.domain.Money;
import com.example.solid.domain.Order;

public interface ShippingEstimator {
	
	Money shippingFor(Order order);

	String method();
	
}
