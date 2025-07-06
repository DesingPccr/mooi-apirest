package com.mooi.shared.util;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class InfoResponse {
    private int code;
    private String message;

    public InfoResponse() {
    }

    public InfoResponse(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public InfoResponse(String message) {
        this.message = message;
    }

    public int getCode() {
        if (code == 0) {
            return HttpStatus.INTERNAL_SERVER_ERROR.value();
        }
        return code;
    }
}
