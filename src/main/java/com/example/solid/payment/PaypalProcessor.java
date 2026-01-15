
package com.example.solid.payment;

import com.example.solid.domain.Money;

public class PaypalProcessor implements PaymentProcessor {
	
	@Override
	public void charge(String customerEmail, Money amount) {
		System.out.println("[PayPal] Charged " + customerEmail + " " + amount);
	}

	@Override
	public String provider() {
		return "PayPal";
	}
	
}