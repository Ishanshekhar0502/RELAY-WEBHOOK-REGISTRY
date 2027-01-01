package dev.relay.platform.exception;

public class InvalidStateException extends BackendException{

    public InvalidStateException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }
}
