package com.mythoria.characterservice.exception;

public class PlayerServiceUnavailableException extends RuntimeException {

    public PlayerServiceUnavailableException() {
        super("Player Service is temporarily unavailable");
    }
}

