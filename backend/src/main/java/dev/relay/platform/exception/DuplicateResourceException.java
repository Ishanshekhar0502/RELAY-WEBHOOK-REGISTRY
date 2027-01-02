package dev.relay.platform.exception;

public class DuplicateResourceException extends BackendException{
    public DuplicateResourceException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }
}
