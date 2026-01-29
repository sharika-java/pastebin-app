package com.example.demo.exception;

public class PasteNotFoundException extends RuntimeException {

    public PasteNotFoundException(String message) {
        super(message);
    }

    public PasteNotFoundException() {
        super("Paste not found or unavailable");
    }
}
