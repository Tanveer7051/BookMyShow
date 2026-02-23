package com.cfs.bms.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name="movies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 5000)
    private String description;
    private String language;
    private String genre;
    private Integer durationMins;
    private String releaseDate;


    private Double rating;
    @Column(length = 10000)
    private String posterUrl;

    @OneToMany(mappedBy = "movie",cascade = CascadeType.ALL)
    private List<Show> shows;

//    link with user
//    @ManyToMany(mappedBy = "favoriteMovies")
//    private List<User> users;
}
