package com.bruna.library_api.member.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record MemberRequest(
        @NotBlank (message = "Name cannot be empty")
        String name,
        @NotBlank (message = "Email cannot be empty")
        @Email
        String email
) {
}
