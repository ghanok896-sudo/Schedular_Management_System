package com.emailnotificaion.schedular.service.impl;

import com.emailnotificaion.schedular.service.EmailService;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.emailnotificaion.schedular.entity.EmailLog;
import com.emailnotificaion.schedular.repository.EmailLogRepository;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EmailServiceImpl implements EmailService {
	
	
	  private static final Logger logger =
	  LoggerFactory.getLogger(EmailServiceImpl.class);
	 

    private final JavaMailSender mailSender;
    private final EmailLogRepository emailLogRepository;

    public EmailServiceImpl(JavaMailSender mailSender, EmailLogRepository emailLogRepository) {
        this.mailSender = mailSender;
        this.emailLogRepository=emailLogRepository;
    }

    @Override
    public void sendEmail(String to,
                          String subject,
                          String body,
                          String emailType) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        EmailLog log = new EmailLog();

        log.setRecipientEmail(to);
        log.setEmailType(emailType);
        log.setSentTime(LocalDateTime.now());

        try {

            mailSender.send(message);

            log.setStatus("SUCCESS");

            logger.info("Email sent successfully to {}", to);

        } catch (Exception e) {

            log.setStatus("FAILED");
            log.setErrorMessage(e.getMessage());

            logger.error("Email sending failed for {} : {}", to, e.getMessage());
        }

        emailLogRepository.save(log);
    }
}