# SOLID Ecommerce

How this demonstrates SOLID

## S — Single Responsibility
CheckoutService orchestrates checkout only; it doesn’t do payments, notifies, or compute taxes itself.
*Policy, *Calculator, *Estimator, *Processor, and *Notifier each handle a single concern.

## O — Open/Closed
Add a new discount (e.g., BlackFridayDiscount), tax region, shipping method, or payment provider by creating a new class implementing the relevant interface—no changes to CheckoutService.

## L — Liskov Substitution
Anywhere a DiscountPolicy is expected calculates the proper discount.
This principle is violated in CouponDiscount implementation because if the coupon is not valid throws an Exception

## I — Interface Segregation
Small, focused interfaces: DiscountPolicy, TaxCalculator, ShippingEstimator, PaymentProcessor, Notifier, InventoryRepository.
Clients depend only on what they use.

## D — Dependency Inversion
CheckoutService depends on abstractions (interfaces), injected via constructor.
High-level policy doesn’t depend on low-level details (Stripe, Email etc.); both depend on abstractions.