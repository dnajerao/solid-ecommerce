package com.example.solid.domain;

public class Coupon {

	private String name;

	private Money value;

	public Coupon(String name, Money value) {
		super();
		this.name = name;
		this.value = value;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Money getValue() {
		return value;
	}

	public void setValue(Money value) {
		this.value = value;
	}

}
