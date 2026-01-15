
package com.example.solid.notification;

public interface Notifier {
	
	void send(String to, String subject, String body);

	String channel();
	
}
