package base_package.controller;

import base_package.model.ErrorResponse;
import base_package.service.exception.InvalidQrKodException;
import base_package.service.exception.TicketNotFoundException;
import base_package.service.exception.VisitorNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(VisitorNotFoundException.class)
    public ResponseEntity<ErrorResponse> visitorNotFound(VisitorNotFoundException ex){
        return ResponseEntity.status(404).body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<ErrorResponse> ticketNotFound(TicketNotFoundException ex){
        return ResponseEntity.status(404).body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(InvalidQrKodException.class)
    public ResponseEntity<ErrorResponse> invalidQrKod(InvalidQrKodException ex){
        return ResponseEntity.status(401).body(new ErrorResponse(ex.getMessage()));
    }
}
