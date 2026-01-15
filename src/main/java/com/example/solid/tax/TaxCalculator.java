
package com.example.solid.tax;

import com.example.solid.domain.Money;
import com.example.solid.domain.Order;

public interface TaxCalculator {
	
	Money taxFor(Order order, Money netAmount);

	String region();
	
}
