package com.ftr.ftr_user.utility;

import com.ftr.ftr_user.exception.FTRUserException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class UserExceptionControllerAdvice {

    @ExceptionHandler(FTRUserException.class)
    public ResponseEntity<ErrorInfo> handleFTRUserException(FTRUserException ex) {
        ErrorInfo errorInfo = new ErrorInfo();
        errorInfo.setErrorMessage(ex.getMessage());
        errorInfo.setErrorCode(HttpStatus.BAD_REQUEST.value());
        return new ResponseEntity<>(errorInfo, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
    public ResponseEntity<ErrorInfo> handleDataIntegrityViolation(org.springframework.dao.DataIntegrityViolationException ex) {
        ErrorInfo errorInfo = new ErrorInfo();
        Throwable root = ex.getRootCause();
        String message = null;
        if (root != null) {
            message = root.getMessage();
            if (message != null && message.toLowerCase().contains("duplicate")) {
                errorInfo.setErrorMessage("Duplicate entry: " + message);
                errorInfo.setErrorCode(HttpStatus.CONFLICT.value());
                return new ResponseEntity<>(errorInfo, HttpStatus.CONFLICT);
            }
        }
        errorInfo.setErrorMessage("Data integrity violation: " + ex.getMessage());
        errorInfo.setErrorCode(HttpStatus.CONFLICT.value());
        return new ResponseEntity<>(errorInfo, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorInfo> handleGenericException(Exception ex) {
        ErrorInfo errorInfo = new ErrorInfo();
        errorInfo.setErrorMessage("An unexpected error occurred: " + ex.getMessage());
        errorInfo.setErrorCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        return new ResponseEntity<>(errorInfo, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
