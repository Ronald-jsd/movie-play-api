package com.platzi.platzi_play.persistence.mapper;

import com.platzi.platzi_play.domain.dto.MovieDto;
import com.platzi.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi.platzi_play.persistence.entity.MovieEntity;
import org.mapstruct.*;

import java.util.List;


@Mapper(componentModel = "spring", uses = {GenreMapper.class}) //agregamos nuestro mapeador personalziado a usar
public interface MovieMapper {


    @Mapping(source = "titulo", target = "title")
    @Mapping(source = "duracion", target = "duration")
    @Mapping(source = "genero", target = "genre", qualifiedByName = "stringToGenre") // AGREGAMOS EL METODO PERSONALIZADO DE STRING A ENUM
    @Mapping(source = "clasificacion", target = "rating")
    @Mapping(source = "fechaEstreno", target = "releaseDate")
    @Mapping(source = "estado", target = "state", qualifiedByName = "estadoToBoolean")
    MovieDto toDto (MovieEntity entity); //devuelve a ingles
    List<MovieDto> toDto (List<MovieEntity>entities);

    @InheritInverseConfiguration
    @Mapping(source = "genre", target = "genero", qualifiedByName = "genreToString")
    @Mapping(source = "state", target = "estado", qualifiedByName = "booleanToEstado")
    MovieEntity toEntity(MovieDto dto);

    @Mapping(target = "titulo", source = "title")
    @Mapping(target = "fechaEstreno", source = "releaseDate")
    @Mapping(target = "clasificacion", source = "rating")
    void updateEntityFromDto(UpdateMovieDto updateMovieDto, @MappingTarget MovieEntity movieEntity);


    @Named("estadoToBoolean")
    static Boolean estadoToBoolean(String estado){
        return "D".equalsIgnoreCase(estado);
    }

    @Named("booleanToEstado")
    static String booleanToEstado(Boolean estado){
        return Boolean.TRUE.equals(estado) ? "D" : "I"; // "I" si es inactivo
    }

}

