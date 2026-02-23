package com.cfs.bms.repository;

import com.cfs.bms.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie,Long>
{
    List<Movie> findByLanguage(String language);

//    List<Movie> findByTitle(String title);

    List<Movie> findByTitleContainingIgnoreCase(String title);

//    List<Movie> findByGenre(String genre);
//
//    List<Movie> findByTitleContaining(String title);
//
//    List<Movie> findAllByUserId(Long id);
}
