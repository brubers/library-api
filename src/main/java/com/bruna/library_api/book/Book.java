package com.bruna.library_api.book;

import com.bruna.library_api.author.Author;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //database will create the id by itself
    @Setter(AccessLevel.NONE) //prevents setter generation specifically for ID
    private Long id;

    private String title;

    @Column(unique = true) //column is use din jpa to configure how an attribute of an entity will be mapped -> basically alters its characteristics
    private String isbn;
    @Column(name = "publicationYear")
    private Integer year;
    private String category;

    @ManyToOne
    @JoinColumn(name = "author_id") // used to define the column which will be used as foreign key
    private Author author;

    private Integer totalCopies;
    private Integer availableCopies;

    public Book(String title, String isbn, Integer year, String category, Author author, Integer totalCopies) {
        this.title = title;
        this.isbn = isbn;
        this.year = year;
        this.category = category;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies; //makes more sense start availableCopies as totalCopies
    }
}
