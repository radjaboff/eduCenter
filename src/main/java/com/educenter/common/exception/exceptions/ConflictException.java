package com.educenter.common.exception.exceptions;

/** Ziddiyat bo'lganda (409). */
public class ConflictException extends RuntimeException {
    /** Xato matni bilan exception yaratadi. */
    public ConflictException(String message) {
        super(message);
    }
}
