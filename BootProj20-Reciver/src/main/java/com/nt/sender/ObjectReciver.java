package com.nt.sender;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.nt.model.ActorInfo;

@Component
public class ObjectReciver {

	@Autowired
	private JmsTemplate template;
	
	@Scheduled(cron="* 1 * * * *")
	public void senderObjectasDataAsMessage() {
		// prepare object
		ActorInfo a1=new ActorInfo(123,"Sharuk","Mumbai");
		// send object as message
		template.convertAndSend( "obj1",a1);
		System.out.println("Object send as message sucessfully");
		
	}
	
}
