package com.mooi.service.security.dto.response;

import com.mooi.service.security.model.Menu;

import java.util.List;

public record AccessResponse(
        List<Menu> menus,
        List<String> permissions
) {}
