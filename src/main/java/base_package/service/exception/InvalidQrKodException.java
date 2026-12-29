package base_package.service.exception;

public class InvalidQrKodException extends RuntimeException {
    public InvalidQrKodException(String message) {
        super(message);
    }
}
