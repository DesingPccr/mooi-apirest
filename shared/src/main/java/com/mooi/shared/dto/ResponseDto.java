package com.mooi.shared.dto;

import com.mooi.shared.util.InfoResponse;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseDto<T> extends InfoResponse {
    private T body;
}
