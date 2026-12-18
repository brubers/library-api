package com.bruna.library_api.book.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record BookRequest(
        @NotBlank(message = "Book title cannot be empty")
        String title,
        @NotBlank(message = "ISBN cannot be empty")
        String isbn,
        Integer year,
        String category,
        @NotNull //object cant be null
        Long authorId,
        @NotNull
        @PositiveOrZero //less than zero not permitted
        Integer totalCopies
) {
}
