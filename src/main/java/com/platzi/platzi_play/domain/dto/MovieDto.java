package com.platzi.platzi_play.domain.dto;

import com.platzi.platzi_play.domain.Genre;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record MovieDto(
        Long id,
        @NotBlank(message = "Titulo es obligatorio")
        String title,
        Integer duration,
        Genre genre,
        @PastOrPresent(message = "La fecha de lanzamiento debe ser anteior a la fecha actual")
        LocalDate releaseDate,
        @Min(value = 0, message = "El rating no puede ser menor que 0")
        @Max(value = 5, message = "El ratin no puede ser mayor que 5")
        Double rating,
        Boolean state
) {
}
