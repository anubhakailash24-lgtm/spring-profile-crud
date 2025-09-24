package com.example.profile;

import java.time.Instant;

public record ProfileResponse(Long id, String name, String email, String phone, Instant createdAt) {
    public static ProfileResponse from(Profile p) {
        return new ProfileResponse(p.getId(), p.getName(), p.getEmail(), p.getPhone(), p.getCreatedAt());
    }
}
