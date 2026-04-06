package com.example.ratingsservice.models;

import lombok.*;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "ratings")
@AllArgsConstructor
@Getter
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "movie_id", nullable = false)
    private String movieId;

    @Column(name = "rating", nullable = false)
    private int rating;

    // Required by JPA
    public Rating() {}

    // for testing the old version of the ratings
    public Rating(String movieId, int rating) {
        this.id = UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE;
        this.movieId = movieId;
        this.userId = UUID.randomUUID().toString();
        this.rating = rating;
    }
}