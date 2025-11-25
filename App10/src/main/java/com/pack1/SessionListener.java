package com.pack1;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionActivationListener;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionIdListener;
import javax.servlet.http.HttpSessionListener;
@WebListener
public class SessionListener implements HttpSessionListener , HttpSessionAttributeListener{
	@Override
	public void sessionCreated(HttpSessionEvent hse) {
		System.out.println("Session Object Created ");
		
		
	}
	
	@Override
	public void sessionDestroyed(HttpSessionEvent hse) {
		System.out.println("Session Object Destroyed ");
		
		
	}
	@Override
	public void attributeAdded(HttpSessionBindingEvent hsbe) {
		System.out.println("Attribute Added to The Session :"+hsbe.getName());
		
		
	}
	@Override
	public void attributeRemoved(HttpSessionBindingEvent hsbe) {
		System.out.println("Attribute Removed From Session ");
		
		
	}

}
