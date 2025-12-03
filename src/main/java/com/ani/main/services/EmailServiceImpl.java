package com.ani.main.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService
{
	@Autowired
	private JavaMailSender EmailSender;

	@Override
	public void sendEmail(String to, String subject, String Body) 
	{
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(to);
		message.setSubject(subject);
		message.setText(Body);
		message.setFrom("rhythmospprt@gmail.com");
		EmailSender.send(message);
	}

}
