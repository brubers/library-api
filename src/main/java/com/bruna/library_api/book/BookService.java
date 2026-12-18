package com.bruna.library_api.book;

import com.bruna.library_api.author.Author;
import com.bruna.library_api.author.AuthorRepository;
import com.bruna.library_api.author.dto.AuthorResponse;
import com.bruna.library_api.book.dto.BookRequest;
import com.bruna.library_api.book.dto.BookResponse;
import com.bruna.library_api.common.exception.BusinessException;
import com.bruna.library_api.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository; //authorRepository to help us find the author by its id when creating a new book

    @Autowired
    public BookService(BookRepository bookRepository, AuthorRepository authorRepository){
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public Book toEntity(BookRequest request){
        Book bookEntity = new Book();

        //use construtor later
        bookEntity.setTitle(request.title());
        bookEntity.setIsbn(request.isbn());
        bookEntity.setYear(request.year());
        bookEntity.setCategory(request.category());

        bookEntity.setAuthor(findAuthorById(request.authorId())); //recalling method findById to search for reqeuested authorId

        bookEntity.setTotalCopies(request.totalCopies());
        bookEntity.setAvailableCopies(request.totalCopies());

        return bookEntity;

    }

    public BookResponse toBookResponse(Book book){
        return new BookResponse(book.getId(),
                book.getTitle(),book.getIsbn(),
                book.getYear(),book.getCategory(),
                toAuthorResponse(book.getAuthor()),
                book.getTotalCopies(),
                book.getAvailableCopies());
    }

    private AuthorResponse toAuthorResponse(Author author){ //method to help transform author into authorresponse to put into our bookresponse
        return new AuthorResponse(author.getId(), author.getName(), author.getNationality()); //entity to response
    }

    public Author findAuthorById(Long id) {
        Optional<Author> author = authorRepository.findById(id);
        return author.orElseThrow(() -> new ResourceNotFoundException("Author not found"));
    }

    public BookResponse createBook(BookRequest bookRequest){
        if (bookRepository.existsByIsbn(bookRequest.isbn())){
            throw new BusinessException("A book with this ISBN already exists");
        }
        Book book = toEntity(bookRequest);
        return toBookResponse(bookRepository.save(book));
    }

    public List<BookResponse> findAllBooks(){
        return bookRepository.findAll().
                stream()
                .map(this::toBookResponse)//applies a function to each stream element and returns a stream of transformed elements
                .toList();
    }

    public BookResponse findBookById(Long id){
        Optional<Book> optionalBook = bookRepository.findById(id);
        return optionalBook
                .map(this::toBookResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
    }

    public BookResponse updateBook(BookRequest bookRequest, Long id){
        Book book = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        //updating
        book.setTitle(bookRequest.title());
        book.setIsbn(bookRequest.isbn());
        book.setYear(bookRequest.year());
        book.setCategory(bookRequest.category());

        book.setAuthor(findAuthorById(bookRequest.authorId())); //updating author

        int borrowedCopies = book.getTotalCopies() - book.getAvailableCopies(); //service rule, borrowed copies cannot be more than total copies
        if(bookRequest.totalCopies() < borrowedCopies){
            throw new BusinessException("Total copies cannot be less than borrowed");
        }

        book.setTotalCopies(bookRequest.totalCopies());
        book.setAvailableCopies(bookRequest.totalCopies() - borrowedCopies);

        return toBookResponse(bookRepository.save(book));
    }

    public void deleteBook(Long id){
        Book book = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        bookRepository.delete(book);
    }
}
