package com.mythoria.characterservice.exception;

public class CharacterNotFoundException extends RuntimeException {

    public CharacterNotFoundException(Long id) {
        super("Character with id " + id + " not found");
    }
}