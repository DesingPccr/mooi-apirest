package com.mooi.service.security.dto;

import lombok.Builder;

@Builder
public record LoginRequestDto(String email, String password) { }
