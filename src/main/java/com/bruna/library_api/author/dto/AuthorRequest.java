package com.bruna.library_api.author.dto;

import jakarta.validation.constraints.NotBlank;

//record is a special type of class designed to hold immutable data
public record AuthorRequest( //request is data received by the api
        @NotBlank(message = "Author name cannot be blank.") //when creating a new author name can't be blank
        String name,
        String nationality
) { }
