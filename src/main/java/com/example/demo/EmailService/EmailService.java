package com.example.demo.EmailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {


@Autowired
public JavaMailSender javaMailSender;

@Autowired
public TemplateEngine templateEngine;

	public void sendSimpleMail(String fromEmail, String toEmail, String subject, String mailBody) 
	{
		
		SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
		
		simpleMailMessage.setFrom(fromEmail);
		simpleMailMessage.setTo(toEmail);
		simpleMailMessage.setSubject(subject);
		simpleMailMessage.setText(mailBody);
		
		javaMailSender.send(simpleMailMessage);
	}
	
	public void sendHtmlMail(String fromEmail,String toEmail,String subject,String mailBody) throws MessagingException 
	{
		MimeMessage mimeMessage = javaMailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,true,"UTF-8");
		
		helper.setFrom(fromEmail);
		helper.setTo(toEmail);
		helper.setSubject(subject);
		helper.setText(mailBody,true);
		
		javaMailSender.send(mimeMessage);
	}
	
	public void sendHtmlTemplateEmail(String fromEmail,String toEmail,String subject,String fileName) throws MessagingException
	{
		Context context = new Context();
		
		String mailBody = templateEngine.process(fileName, context);
		
		MimeMessage mimeMessage = javaMailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,true,"UTF-8");
		
		helper.setFrom(fromEmail);
		helper.setTo(toEmail);
		helper.setSubject(subject);
		helper.setText(mailBody,true);
		
		javaMailSender.send(mimeMessage);
		
	}
	
	
}
