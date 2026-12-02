package com.pratikshat.exicom.config;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

import org.springframework.beans.factory.annotation.Autowired;

@WebListener
public class CustomeHttpSessionListener implements HttpSessionListener{
	@Autowired
	com.pratikshat.exicom.repository.UserLoginUpdateRepository dbUpdate;
	
	public void sessionCreated(HttpSessionEvent event) {
		
	}
	public void sessionDestroyed(HttpSessionEvent event) {
		//dbUpdate.updateActiveByLastSessionId(false, event.getSession().getId());
	}
}
