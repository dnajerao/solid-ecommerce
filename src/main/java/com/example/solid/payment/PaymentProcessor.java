
package com.example.solid.payment;

import com.example.solid.domain.Money;

public interface PaymentProcessor {
	
	void charge(String customerEmail, Money amount);

	String provider();
	
}
