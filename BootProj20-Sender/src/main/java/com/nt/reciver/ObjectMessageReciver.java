package com.nt.reciver;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import com.nt.model.ActorInfo;
@Component
public class ObjectMessageReciver {
	
	@JmsListener(destination = "obj1")
	public void reciveMessage(ActorInfo  actor) {
		System.out.println("Message Recive: "+actor);
		
	}

}
