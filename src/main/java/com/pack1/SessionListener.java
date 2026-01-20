package com.pack1;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionBindingEvent;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class SessionListener implements HttpSessionListener,HttpSessionAttributeListener{
	public void sessionCreated(HttpSessionEvent hse) {
		System.out.println("Session Object is created.");
	}
	
	public void  sessionDestroyed(HttpSessionEvent hse) {
		System.out.println("Session Object is created.");
	}
	
	public void attributeAdded(HttpSessionBindingEvent hsbe) {
		System.out.println("Session Object is created : "+hsbe.getName());
	}
	
	public void attributeRemoved(HttpSessionBindingEvent hsbe) {
		System.out.println("Attribute removed from the context Object.");
	}
}