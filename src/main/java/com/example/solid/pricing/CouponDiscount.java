
package com.example.solid.pricing;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import com.example.solid.domain.Coupon;
import com.example.solid.domain.Money;
import com.example.solid.domain.Order;

public class CouponDiscount implements DiscountPolicy {

	private final String couponCode;

	private final List<Coupon> validCoupons;

	public CouponDiscount(String couponCode) {
		this.couponCode = couponCode;

		this.validCoupons = List.of( //
				new Coupon("MELI100", new Money(new BigDecimal(100))), //
				new Coupon("MELI200", new Money(new BigDecimal(100))) //
		);

	}

	@Override
	public Money discountFor(Order order) {

		Optional<Coupon> coupon = this.validCoupons //
				.stream() //
				.filter(c -> c.getName().equals("WELCOME10")) //
				.findFirst();

		// This breaks the Liskov's substitution principle, why?
		// The parent promised to always return a Money
		// The child throws a crash for some orders
		// Code calling the base type can't predict this change
		if (coupon.isEmpty())
			throw new NoSuchElementException("Coupon not valid");

		return coupon.get().getValue();
	}

	@Override
	public String name() {
		return "Coupon (" + couponCode + ")";
	}

}
