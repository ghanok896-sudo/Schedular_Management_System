package com.emailnotificaion.schedular.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.emailnotificaion.schedular.entity.EmailLog;
import com.emailnotificaion.schedular.entity.User;
import com.emailnotificaion.schedular.repository.EmailLogRepository;
import com.emailnotificaion.schedular.repository.UserRepository;
import com.emailnotificaion.schedular.service.EmailService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class EmailScheduler {
	
	private static final Logger logger =
	        LoggerFactory.getLogger(EmailScheduler.class);
	
	   private final UserRepository userRepository;
	    private final EmailService emailService;
	    private final EmailLogRepository emailLogRepository;

	    public EmailScheduler(UserRepository userRepository,
	                          EmailService emailService,EmailLogRepository emailLogRepository) {
	        this.userRepository = userRepository;
	        this.emailService = emailService;
	        this.emailLogRepository= emailLogRepository;
	    }
	    
	    //sendDailyReminder
		/*
		 * @Scheduled(fixedRate = 30000) public void sendDailyRemainder2() { List<User>
		 * users = userRepository.findAll();
		 * 
		 * for (User user : users) {
		 * 
		 * emailService.sendEmail( user.getEmail(), "D",
		 * "This is your daily reminder email.", "DAILY_REMINDER" );
		 * 
		 * } logger.info("Daily Reminder Scheduler Executed"); }
		 */
		/* @Scheduled(cron="0 0 * * * ?") */
	    public void sendDailyReminder() {

	        List<User> users = userRepository.findAll();

	        for (User user : users) {

	            emailService.sendEmail(
	                    user.getEmail(),
	                    "Daily Reminder",
	                    "This is your daily reminder email.",
	                    "DAILY_REMINDER"
	            );
	        }

	        logger.info("Daily Reminder Scheduler Executed");
	    }
	    
	    //sendWeeklySummary
	   @Scheduled(fixedRate = 60000)
		/*
		 * @Scheduled(cron="0 0 9 * * ?")
		 * 
		 * @Scheduled(cron="0 0 1 * * ?")
		 */
	    public void sendWeeklySummary() {

	        List<User> users = userRepository.findAll();

	        logger.info("Weekly Summary Scheduler Started");

	        for (User user : users) {

	            emailService.sendEmail(
	                    user.getEmail(),
	                    "Weekly Summary",
	                    "This is your weekly summary email.",
	                    "WEEKLY_SUMMARY"
	            );

	            logger.info("Weekly summary sent to: {}", user.getEmail());
	        }

	        logger.info("Weekly Summary Scheduler Completed");
	    }
	   
	   //retryFailedEmails
	    @Scheduled(fixedRate = 120000)
	    public void retryFailedEmails() {

	        List<EmailLog> failedEmails =
	                emailLogRepository.findByStatus("FAILED");

	        logger.info("Retry Scheduler Started");

	        for (EmailLog log : failedEmails) {

	            try {

	                emailService.sendEmail(
	                        log.getRecipientEmail(),
	                        "Retry Email",
	                        "Retrying failed email.",
	                        log.getEmailType()
	                );

	                logger.info("Retry successful for: {}", log.getRecipientEmail());

	            } catch (Exception e) {

	            	logger.error("Retry failed for: {}", log.getRecipientEmail());
	            }
	        }

	        logger.info("Retry Scheduler Completed");
	    }
	    
}