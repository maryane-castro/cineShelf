package com.cineShelf.controller.response;

import lombok.Builder;

@Builder
public record CategoryResponse(Long id, String name) {
}
