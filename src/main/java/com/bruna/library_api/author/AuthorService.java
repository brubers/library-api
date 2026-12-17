package com.bruna.library_api.author;

import com.bruna.library_api.author.dto.AuthorRequest;
import com.bruna.library_api.author.dto.AuthorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;

    @Autowired //dependency injection, could remove @autowired since spring recognizes one constructor as the autowired.
    public AuthorService(AuthorRepository authorRepository){
        this.authorRepository = authorRepository;
    }

    private Author toEntity(AuthorRequest request){//authorRequest is a dto, so we transform it to entity to operate
        Author authorEntity = new Author();
        authorEntity.setName(request.name());
        authorEntity.setNationality(request.nationality());
        return authorEntity;
    }

    private AuthorResponse toResponse(Author author){
        return new AuthorResponse(author.getId(), author.getName(), author.getNationality()); //entity to response
    }

    public AuthorResponse createAuthor(AuthorRequest request){
        Author author = toEntity(request);  //request is what we received from client, then we change it to entity
        return toResponse(authorRepository.save(author));   //saving entity in our database and returning the response to our client
    }

    public List<AuthorResponse> findAll(){ //class returns a list of authorResponse ->remember, author response is what our client will get!
        return authorRepository.findAll()
                .stream()//processing sequences of elements with functional style operations
                .map(this::toResponse) //applies  a function to each stream element and returns a stream of transformed elements
                .toList();
        }

    public AuthorResponse findbyId(Long id){
        Optional<Author> optionalAuthor = authorRepository.findById(id);
        return optionalAuthor.map(this::toResponse) //if optional isn't empty, toResponse returns our author response, else, it will throw an exception
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found")); //404 error in case we dont find desired author
    }

    public AuthorResponse updateAuthor(Long id, AuthorRequest authorRequest){
        Author author = authorRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found")); //find author, else, throw an error

        author.setNationality(authorRequest.nationality()); //updating
        author.setName(authorRequest.name());

        Author savedAuthor = authorRepository.save(author); //using save return to change into to response

        return toResponse(savedAuthor);

    }

    public void deleteAuthor(Long id){
        Author author = authorRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found"));
        authorRepository.delete(author);
    }
}


