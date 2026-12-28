package com.mythoria.wordservice.exception;

public class MapNotFoundException extends RuntimeException {

    public MapNotFoundException(Long id) {
        super("Map with id " + id + " not found");
    }
}
