
package com.example.solid.tax;

import java.math.BigDecimal;

import com.example.solid.domain.Money;
import com.example.solid.domain.Order;

public class MexicoVatTax implements TaxCalculator {
	
	private static final BigDecimal VAT = new BigDecimal("0.16"); // simplified IVA 16%

	@Override
	public Money taxFor(Order order, Money netAmount) {
		return netAmount.multiply(VAT);
	}

	@Override
	public String region() {
		return "MX";
	}
	
}
