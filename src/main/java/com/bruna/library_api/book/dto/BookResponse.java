package com.bruna.library_api.book.dto;


import com.bruna.library_api.author.dto.AuthorResponse;


public record BookResponse(
        Long id,
        String title,
        String isbn,
        Integer year,
        String category,
        AuthorResponse author, //return authorResponse instead of a entity
        Integer totalCopies,
        Integer availableCopies

) {
}
