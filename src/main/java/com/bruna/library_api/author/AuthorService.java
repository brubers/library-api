package com.bruna.library_api.author;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;

    @Autowired //dependency injection, could remove @autowired since spring recognizes one constructor as the autowired.
    public AuthorService(AuthorRepository authorRepository){
        this.authorRepository = authorRepository;
    }


}
