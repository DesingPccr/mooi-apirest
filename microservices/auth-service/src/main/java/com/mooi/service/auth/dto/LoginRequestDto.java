package com.mooi.service.auth.dto;

import lombok.Builder;

@Builder
public record LoginRequestDto(String email, String password) { }
