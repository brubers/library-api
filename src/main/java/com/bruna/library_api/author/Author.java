package com.bruna.library_api.author;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter //lombok creates getters to all instance variables
@NoArgsConstructor
public class Author {

    @Id //using this instance as an ID
    @GeneratedValue(strategy = GenerationType.IDENTITY) //database will create the id by itself
    private Long id;
    @Setter
    private String name;
    @Setter
    private String nationality;

    public Author(String name, String nationality){
        this.name = name;
        this.nationality = nationality;
    }

}
