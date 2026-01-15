
package com.example.solid.notification;

public class EmailNotifier implements Notifier {
	
	@Override
	public void send(String to, String subject, String body) {
		System.out.println("[Email] to " + to + " | " + subject + " | " + body);
	}

	@Override
	public String channel() {
		return "Email";
	}
	
}
