package com.platzi.platzi_play.persistence.crud;

import com.platzi.platzi_play.persistence.entity.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CrudMovieEntity extends JpaRepository<MovieEntity, Long> {
    Optional<MovieEntity> findByTituloContainingIgnoreCase(String title);
}
