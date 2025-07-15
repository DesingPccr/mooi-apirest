package com.mooi.shared.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailRequest {
    private String to;
    private String username;
    private String activationCode;

    // Constructor
//    public EmailRequest(String to, String username, String activationCode) {
//        this.to = to;
//        this.username = username;
//        this.activationCode = activationCode;
//    }

    // Getters y setters
}
//@Builder
//public record EmailRequest(
//        String to,
//        String username,
//        String activationCode
////        String to,
////        String subject,
////        String body
//) {}