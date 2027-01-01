package dev.relay.platform.exception;

public abstract class BackendException extends RuntimeException {

    private final ErrorCode errorCode;

    protected BackendException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }
}
