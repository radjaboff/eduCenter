package com.educenter.common.exception.exceptions;

/** Ma'lumot topilmaganda (404). */
public class NotFoundException extends RuntimeException {
    /** Xato matni bilan exception yaratadi. */
    public NotFoundException(String message) {
        super(message);
    }
}
