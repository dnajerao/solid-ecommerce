
package com.example.solid.payment;

import com.example.solid.domain.Money;

public class StripeProcessor implements PaymentProcessor {
	
	@Override
	public void charge(String customerEmail, Money amount) {
		System.out.println("[Stripe] Charged " + customerEmail + " " + amount);
	}

	@Override
	public String provider() {
		return "Stripe";
	}
	
}
