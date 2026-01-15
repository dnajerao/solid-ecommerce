
package com.example.solid.notification;

public class SmsNotifier implements Notifier {
	
	@Override
	public void send(String to, String subject, String body) {
		System.out.println("[SMS] to " + to + " | " + subject + " | " + body);
	}

	@Override
	public String channel() {
		return "SMS";
	}
}
