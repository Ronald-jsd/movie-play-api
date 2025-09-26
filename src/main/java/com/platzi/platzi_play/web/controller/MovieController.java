package com.platzi.platzi_play.web.controller;

import com.platzi.platzi_play.domain.dto.MovieDto;
import com.platzi.platzi_play.domain.dto.SuggestRequestDto;
import com.platzi.platzi_play.domain.dto.UpdateMovieDto;
import com.platzi.platzi_play.domain.service.IPlatziPlayAiService;
import com.platzi.platzi_play.domain.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@Tag(name = "Movies", description = "Operations about movies of PlatziPlay")//swagger
public class MovieController {


    private final MovieService movieService;
    private  final IPlatziPlayAiService iPlatziPlayAiService;


    public MovieController(MovieService movieService,  IPlatziPlayAiService iPlatziPlayAiService) {
        this.movieService = movieService;
        this.iPlatziPlayAiService = iPlatziPlayAiService;
    }

    @GetMapping
    public ResponseEntity<List<MovieDto>> get (){
        return ResponseEntity.ok(this.movieService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a movie by id",
               description = "Retorna la pelicula que coincida con el id enviado",
                responses = {
                    @ApiResponse(responseCode = "200", description = "Pelicula Encontrada"),
                    @ApiResponse(responseCode = "404", description = "Pelicula no encontrada", content = @Content)
                })
    public ResponseEntity<MovieDto> getById(@Parameter(description = "Identificador de la pelicula a recuperar ", example = "9") @PathVariable Long id){ //Content y parameter
        return ResponseEntity.ok( this.movieService.getById(id));
    }

    @PostMapping
    public ResponseEntity<MovieDto> add(@RequestBody @Valid MovieDto movieDto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body( this.movieService.add(movieDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> update(@PathVariable Long id,
                                           @RequestBody @Valid UpdateMovieDto movieDto){
        return ResponseEntity.ok(this.movieService.updateMovieDto(id, movieDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        if ( this.movieService.getById(id) != null){
            this.movieService.delete(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Movie no encontrada con el id: " + id);
    }


    //IA
    @PostMapping("/suggest")
    public ResponseEntity<String> generateMoviesSuggestion(@RequestBody SuggestRequestDto suggestRequestDto){
        return ResponseEntity.ok(this.iPlatziPlayAiService.generateMoviesSuggestion(suggestRequestDto.userPreferences()));
    }
}
