package com.example.movies.models;

import jakarta.persistence.*;

@Entity
@Table(name = "movies") // nombre de la tabla en la BD
public class Movie {
    @Id // se define la llave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // se autogenera la PK
    private Long id;
    private String title;
    private int year;
    private int votes;
    private double rating;
    @Column(name = "image_url") // se utiliza cuando la columna se llama diferente en la BD
    private String imageUrl;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getVotes() {
        return votes;
    }

    public void setVotes(int votes) {
        this.votes = votes;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}


