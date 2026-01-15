
package com.example.solid.service;

import com.example.solid.domain.Order;
import com.example.solid.domain.Receipt;
import com.example.solid.notification.Notifier;
import com.example.solid.payment.PaymentProcessor;
import com.example.solid.pricing.DiscountPolicy;
import com.example.solid.shipping.ShippingEstimator;
import com.example.solid.tax.TaxCalculator;

public class CheckoutService {

	private final DiscountPolicy discountPolicy;

	private final TaxCalculator taxCalculator;

	private final ShippingEstimator shippingEstimator;

	private final PaymentProcessor paymentProcessor;

	private final Notifier notifier;

	public CheckoutService(DiscountPolicy discountPolicy, TaxCalculator taxCalculator,
			ShippingEstimator shippingEstimator, PaymentProcessor paymentProcessor, Notifier notifier) {
		this.discountPolicy = discountPolicy;
		this.taxCalculator = taxCalculator;
		this.shippingEstimator = shippingEstimator;
		this.paymentProcessor = paymentProcessor;
		this.notifier = notifier;
	}

	public Receipt checkout(Order order) {
		var subtotal = order.subtotal();
		var discount = discountPolicy.discountFor(order);
		var net = subtotal.subtract(discount);
		var shipping = shippingEstimator.shippingFor(order);
		var taxableBase = net.add(shipping);
		var tax = taxCalculator.taxFor(order, taxableBase);
		var total = taxableBase.add(tax);

		paymentProcessor.charge(order.customerEmail(), total);

		String summary = """
				Subtotal: %s
				Discount (%s): -%s
				Shipping (%s): %s
				Tax (%s): %s
				---------------------
				TOTAL: %s
				""".formatted(subtotal, discountPolicy.name(), discount, shippingEstimator.method(), shipping,
				taxCalculator.region(), tax, total);

		notifier.send(order.customerEmail(), "Your Order Receipt", summary);

		return new Receipt(subtotal, discount, shipping, tax, total);
	}

}
