
package com.example.solid.tax;

import java.math.BigDecimal;

import com.example.solid.domain.Money;
import com.example.solid.domain.Order;

public class USTax implements TaxCalculator {
	
	private final BigDecimal stateRate; // e.g., 0.07

	public USTax(BigDecimal stateRate) {
		this.stateRate = stateRate;
	}

	@Override
	public Money taxFor(Order order, Money netAmount) {
		return netAmount.multiply(stateRate);
	}

	@Override
	public String region() {
		return "US";
	}
	
}
