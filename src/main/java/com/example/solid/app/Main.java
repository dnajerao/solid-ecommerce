
package com.example.solid.app;

import java.math.BigDecimal;

import com.example.solid.domain.Order;
import com.example.solid.domain.OrderItem;
import com.example.solid.domain.Product;
import com.example.solid.domain.Receipt;
import com.example.solid.notification.EmailNotifier;
import com.example.solid.notification.Notifier;
import com.example.solid.payment.PaymentProcessor;
import com.example.solid.payment.StripeProcessor;
import com.example.solid.pricing.DiscountPolicy;
import com.example.solid.pricing.PercentageDiscount;
import com.example.solid.repository.InMemoryInventoryRepository;
import com.example.solid.repository.InventoryRepository;
import com.example.solid.service.CheckoutService;
import com.example.solid.shipping.ShippingEstimator;
import com.example.solid.shipping.WeightBasedShipping;
import com.example.solid.tax.MexicoVatTax;
import com.example.solid.tax.TaxCalculator;

public class Main {
	public static void main(String[] args) {

		InventoryRepository inventory = new InMemoryInventoryRepository().seed();

		Order order = new Order("customer@example.com");
		Product laptop = inventory.findBySku("LAP-001");
		Product mouse = inventory.findBySku("MOU-123");
		inventory.reserve(laptop.sku(), 1);
		inventory.reserve(mouse.sku(), 2);
		order.addItem(new OrderItem(laptop, 1));
		order.addItem(new OrderItem(mouse, 2));

		DiscountPolicy discount = new PercentageDiscount(new BigDecimal("0.10"));
		// DiscountPolicy discount = new CouponDiscount("MELI500");

		TaxCalculator tax = new MexicoVatTax();
		ShippingEstimator shipping = new WeightBasedShipping(new BigDecimal("120.00"));
		PaymentProcessor payment = new StripeProcessor();
		Notifier notifier = new EmailNotifier();

		CheckoutService checkout = new CheckoutService(discount, tax, shipping, payment, notifier);
		Receipt receipt = checkout.checkout(order);

		System.out.println(receipt);

	}
}
