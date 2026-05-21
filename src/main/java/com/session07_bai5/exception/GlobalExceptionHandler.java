package com.session07_bai5.exception;


import com.session07_bai5.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Giao dich rui ro cao
    @ExceptionHandler(HighRiskException.class)
    public ResponseEntity<ErrorResponse> handleHighRisk(
            HighRiskException ex) {
        return new ResponseEntity<>(
                new ErrorResponse(400, "HIGH_RISK_TRANSACTION", ex.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }

    // Dia chi vi khong hop le
    @ExceptionHandler(InvalidAddressException.class)
    public ResponseEntity<ErrorResponse> handleInvalidAddress(
            InvalidAddressException ex) {
        return new ResponseEntity<>(
                new ErrorResponse(400, "INVALID_ADDRESS", ex.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }

    // So tien khong hop le
    @ExceptionHandler(InvalidAmountException.class)
    public ResponseEntity<ErrorResponse> handleInvalidAmount(
            InvalidAmountException ex) {
        return new ResponseEntity<>(
                new ErrorResponse(400, "INVALID_AMOUNT", ex.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }

    // Bat moi loi con lai
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(Exception ex) {
        return new ResponseEntity<>(
                new ErrorResponse(500, "INTERNAL_ERROR",
                        "He thong dang gap su co. Vui long thu lai."),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}