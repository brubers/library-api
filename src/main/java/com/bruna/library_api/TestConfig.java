
package com.bruna.library_api;

import com.bruna.library_api.author.Author;
import com.bruna.library_api.author.AuthorRepository;
import com.bruna.library_api.book.Book;
import com.bruna.library_api.book.BookRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    // Constructor injection
    public TestConfig(
            AuthorRepository authorRepository,
            BookRepository bookRepository) {

        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {

        // AUTHORS
        Author machado = authorRepository.save(
                new Author("Machado de Assis", "Brazilian"));

        Author jane = authorRepository.save(
                new Author("Jane Austen", "British"));

        Author orwell = authorRepository.save(
                new Author("George Orwell", "British"));

        Author tolkien = authorRepository.save(
                new Author("J.R.R. Tolkien", "British"));

        Author clarice = authorRepository.save(
                new Author("Clarice Lispector", "Brazilian"));

        Author marquez = authorRepository.save(
                new Author("Gabriel García Márquez", "Colombian"));

        Author hugo = authorRepository.save(
                new Author("Victor Hugo", "French"));

        Author shelley = authorRepository.save(
                new Author("Mary Shelley", "British"));


        // BOOKS
        bookRepository.save(new Book(
                "Dom Casmurro", "9788535910663", 1899,
                "Romance", machado, 5));

        bookRepository.save(new Book(
                "Pride and Prejudice", "9780141439518", 1813,
                "Romance", jane, 4));

        bookRepository.save(new Book(
                "1984", "9780451524935", 1949,
                "Dystopian Fiction", orwell, 6));

        bookRepository.save(new Book(
                "The Hobbit", "9780547928227", 1937,
                "Fantasy", tolkien, 3));

        bookRepository.save(new Book(
                "A Hora da Estrela", "9788520925688", 1977,
                "Literary Fiction", clarice, 5));

        bookRepository.save(new Book(
                "One Hundred Years of Solitude", "9780060883287", 1967,
                "Magical Realism", marquez, 4));

        bookRepository.save(new Book(
                "Les Misérables", "9780451419439", 1862,
                "Historical Fiction", hugo, 2));

        bookRepository.save(new Book(
                "Frankenstein", "9780486282114", 1818,
                "Gothic Fiction", shelley, 3));
    }
}
