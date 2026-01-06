package com.example.dynamicmail.util;

import java.util.Properties;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Component;
import com.example.dynamicmail.entity.MailConfiguration;

@Component
public class MailSenderFactory {

    public JavaMailSender create(MailConfiguration config) {
        JavaMailSenderImpl sender = new JavaMailSenderImpl();
        sender.setHost(config.getSmtpHost());
        sender.setPort(config.getSmtpPort());
        sender.setUsername(config.getUsername());
        sender.setPassword(config.getPassword());
        sender.setProtocol(config.getProtocol());

        Properties props = sender.getJavaMailProperties();
        props.put("mail.smtp.auth", config.isAuthEnabled());
        props.put("mail.smtp.starttls.enable", config.isTlsEnabled());

        return sender;
    }
}
