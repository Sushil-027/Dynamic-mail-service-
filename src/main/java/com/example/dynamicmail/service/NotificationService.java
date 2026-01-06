package com.example.dynamicmail.service;

import com.example.dynamicmail.dto.MailRequestDTO;

public interface NotificationService {
    void sendMail(MailRequestDTO request);
}
