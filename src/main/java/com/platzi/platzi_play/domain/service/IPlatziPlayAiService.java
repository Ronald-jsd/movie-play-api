package com.platzi.platzi_play.domain.service;


import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface IPlatziPlayAiService {

    @UserMessage("""
            Brinda un saludo en menos de 150 caracteres bonito con un estilo de {{plataform}}
            """)
    String generateGreeting(@V("plataform")String plataform);


    @SystemMessage("""
            Eres un experto en cine que recomienda peliculas personalizadas segun los
            gustos del usuario.
            Debes recomendar maximo 3 peliculas.
            No incluyas peliculas que esten por fuerda de la plataforma de platzi-play
            """)
    String generateMoviesSuggestion(@UserMessage String userMessage);
}
