package com.platzi.platzi_play.web.exception;

import com.platzi.platzi_play.domain.exception.ErrorModel;
import com.platzi.platzi_play.domain.exception.MovieAlreadyExistsException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.*;

@RestControllerAdvice
public class RestExceptionHandler {

   @ExceptionHandler(MovieAlreadyExistsException.class)//decimos que e
    public ResponseEntity<ErrorModel> handleException(MovieAlreadyExistsException exception) {
        ErrorModel error = new ErrorModel("move-already-exists ", exception.getMessage() );
        return ResponseEntity.badRequest().body(error);
    }

   @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ErrorModel>> handleException(MethodArgumentNotValidException exception){
        List<ErrorModel> errorsList = new ArrayList<>();
        exception.getBindingResult().getFieldErrors().forEach(error -> {
            errorsList.add(new ErrorModel(error.getField(), error.getDefaultMessage()));
        });
        return ResponseEntity.badRequest().body(errorsList);
    }

    @ExceptionHandler(Exception.class)//CLASE GENERAL DE ERRORES SI LOS ANTERIORES NO SON
    public ResponseEntity<ErrorModel> handleException(Exception exception){
        ErrorModel error = new ErrorModel("unknown-error", exception.getMessage() );
        exception.printStackTrace();
        return ResponseEntity.internalServerError().body(error);
    }

}
