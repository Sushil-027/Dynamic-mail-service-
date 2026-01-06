package com.example.dynamicmail.controller;

import java.util.Map;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.dynamicmail.dto.MailRequestDTO;
import com.example.dynamicmail.service.NotificationService;

@RestController
@RequestMapping("/api")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping("/sendNotification")
    public ResponseEntity<?> sendNotification(@Valid @RequestBody MailRequestDTO request) {
        try {
            service.sendMail(request);
            return ResponseEntity.ok(
                    Map.of("status", "SUCCESS", "message", "Email sent successfully"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(
                    Map.of("status", "FAILED", "error", "Unable to send email"));
        }
    }
}
