package com.example.dynamicmail.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class MailRequestDTO {

    @NotBlank
    @Email
    private String tomail;

    @NotBlank
    private String subject;

    @NotBlank
    private String body;

    public String getTomail() { return tomail; }
    public void setTomail(String tomail) { this.tomail = tomail; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }
}
