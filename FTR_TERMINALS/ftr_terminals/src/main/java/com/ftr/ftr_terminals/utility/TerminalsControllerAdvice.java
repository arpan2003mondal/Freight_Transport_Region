package com.ftr.ftr_terminals.utility;

import com.ftr.ftr_terminals.exception.TerminalsException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TerminalsControllerAdvice {

    @ExceptionHandler(TerminalsException.class)
    public ResponseEntity<ErrorInfo> handleTerminalsException(TerminalsException ex) {
        ErrorInfo errorInfo = new ErrorInfo();
        errorInfo.setErrorMessage(ex.getMessage());
        errorInfo.setErrorCode(400); // Bad Request
        return ResponseEntity.badRequest().body(errorInfo);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorInfo> handleGenericException(Exception ex) {
        ErrorInfo errorInfo = new ErrorInfo();
        errorInfo.setErrorMessage(ex.getMessage());
        errorInfo.setErrorCode(500); // Internal Server Error
        return ResponseEntity.status(500).body(errorInfo);
    }
}
