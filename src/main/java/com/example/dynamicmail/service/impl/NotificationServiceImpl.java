package com.example.dynamicmail.service.impl;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.dynamicmail.dto.MailRequestDTO;
import com.example.dynamicmail.entity.MailConfiguration;
import com.example.dynamicmail.repository.MailConfigRepository;
import com.example.dynamicmail.service.NotificationService;
import com.example.dynamicmail.util.MailSenderFactory;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final MailConfigRepository repository;
    private final MailSenderFactory factory;

    public NotificationServiceImpl(MailConfigRepository repository, MailSenderFactory factory) {
        this.repository = repository;
        this.factory = factory;
    }

    @Override
    public void sendMail(MailRequestDTO request) {
        MailConfiguration config = repository.findByActiveTrue()
                .orElseThrow(() -> new RuntimeException("Mail configuration not found"));

        JavaMailSender sender = factory.create(config);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(config.getUsername());
        message.setTo(request.getTomail());
        message.setSubject(request.getSubject());
        message.setText(request.getBody());

        sender.send(message);
    }
}
