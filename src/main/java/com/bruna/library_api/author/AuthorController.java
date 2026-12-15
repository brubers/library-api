package com.bruna.library_api.author;

import com.bruna.library_api.author.dto.AuthorRequest;
import com.bruna.library_api.author.dto.AuthorResponse;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //receive HTTP
@RequestMapping (value = "/authors")
public class AuthorController {
    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService){ //dependency injection, could remove @autowired since spring recognizes one constructor as the autowired.
        this.authorService = authorService;
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> createAuthor(@RequestBody AuthorRequest authorRequest){
        AuthorResponse authorResponse = authorService.createAuthor(authorRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(authorResponse); //201 CREATED new resource created
    }

    @GetMapping
    public ResponseEntity<List<AuthorResponse>> findAll(){
        List<AuthorResponse> authors = authorService.findAll();

        return ResponseEntity.ok().body(authors);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<AuthorResponse> findById(@PathVariable Long id){ //pathvariable catches a value in a url
        AuthorResponse authorResponse = authorService.findbyId(id);

        return ResponseEntity.ok().body(authorResponse);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<AuthorResponse> updateAuthor(@PathVariable Long id, @RequestBody AuthorRequest authorRequest){
        AuthorResponse authorResponse = authorService.updateAuthor(id, authorRequest);

        return ResponseEntity.ok().body(authorResponse);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id){
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build(); //sucess, no need to have a body
    }





}
