package com.platzi.platzi_play.persistence;

import com.platzi.platzi_play.domain.dto.MovieDto;
import com.platzi.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi.platzi_play.domain.exception.MovieAlreadyExistsException;
import com.platzi.platzi_play.domain.repository.MovieRepository;
import com.platzi.platzi_play.persistence.crud.CrudMovieEntity;
import com.platzi.platzi_play.persistence.entity.MovieEntity;
import com.platzi.platzi_play.persistence.mapper.MovieMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MovieEntityRepository implements MovieRepository {

    private final CrudMovieEntity crudMovieEntity;
    private final MovieMapper movieMapper;

    public MovieEntityRepository(CrudMovieEntity crudMovieEntity, MovieMapper movieMapper) {
        this.crudMovieEntity = crudMovieEntity;
        this.movieMapper = movieMapper;
    }
    @Override
    public List<MovieDto> getAll() {
        List<MovieEntity> entities = crudMovieEntity.findAll();
        return this.movieMapper.toDto(entities);
    }

    @Override
    public MovieDto getById(Long id) {
       return this.crudMovieEntity.findById(id)
               .map(movieMapper::toDto)
               .orElse(null);
    }

    @Override
    public MovieDto save(MovieDto movieDto) {
        Optional<MovieEntity> movieOpt = this.crudMovieEntity.findByTituloContainingIgnoreCase(movieDto.title());
        if(movieOpt.isPresent()){
            throw new MovieAlreadyExistsException(movieDto.title());
        }

        MovieEntity movieEntity = this.movieMapper.toEntity(movieDto);
        return this.movieMapper.toDto(this.crudMovieEntity.save(movieEntity));

    }

    @Override
    public MovieDto update(Long id, UpdateMovieDto updateMovieDto) {

        Optional<MovieEntity> movieOpt = this.crudMovieEntity.findById(id);
        if (movieOpt.isPresent()) {
            MovieEntity movie = movieOpt.get();
            this.movieMapper.updateEntityFromDto(updateMovieDto, movie);
            return movieMapper.toDto(this.crudMovieEntity.save(movie));
        }
        throw new RuntimeException(" No movie with id " + id);
    }

    @Override
    public void deleteById(Long id) {
        this.crudMovieEntity.deleteById(id);
    }

}
