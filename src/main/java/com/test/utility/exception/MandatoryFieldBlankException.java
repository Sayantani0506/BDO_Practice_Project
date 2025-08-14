package com.test.utility.exception;

public class MandatoryFieldBlankException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public MandatoryFieldBlankException(String message) {
        super(message);
    }

    public MandatoryFieldBlankException(String message, Throwable cause) {
        super(message, cause);
    }

    public MandatoryFieldBlankException(Throwable cause) {
        super(cause);
    }
}
