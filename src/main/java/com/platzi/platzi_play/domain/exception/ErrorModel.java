package com.platzi.platzi_play.domain.exception;

public record ErrorModel(
        String type,
        String message
) {
}
