package com.mooi.shared.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailRequest {
    private String to;
    private String username;
    private String activationCode;
}
