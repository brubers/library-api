package com.bruna.library_api.author.dto;

//record is a special type of class designed to hold immutable data
public record AuthorResponse( //response is the data thrown by the api
        Long id,
        String name,
        String nationality
) {

}
