
package com.example.solid.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class Money {
	
	private final BigDecimal amount;
	
	public static final Money ZERO = new Money(BigDecimal.ZERO);

	public Money(BigDecimal amount) {
		this.amount = amount.setScale(2, RoundingMode.HALF_UP);
	}

	public BigDecimal asBigDecimal() {
		return amount;
	}

	public Money add(Money other) {
		return new Money(this.amount.add(other.amount));
	}

	public Money subtract(Money other) {
		return new Money(this.amount.subtract(other.amount));
	}

	public Money multiply(int qty) {
		return new Money(this.amount.multiply(BigDecimal.valueOf(qty)));
	}

	public Money multiply(BigDecimal factor) {
		return new Money(this.amount.multiply(factor));
	}

	@Override
	public String toString() {
		return "$" + amount;
	}

	@Override
	public boolean equals(Object o) {
		return o instanceof Money m && Objects.equals(amount, m.amount);
	}

	@Override
	public int hashCode() {
		return Objects.hash(amount);
	}
}
