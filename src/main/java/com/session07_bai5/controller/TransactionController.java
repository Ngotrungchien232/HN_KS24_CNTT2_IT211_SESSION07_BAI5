package com.session07_bai5.controller;


import com.session07_bai5.dto.TransactionRequest;
import com.session07_bai5.model.Transaction;
import com.session07_bai5.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // Khong co try-catch, khong co logic
    // Chi nhan request va tra ket qua
    @PostMapping
    public ResponseEntity<Transaction> performTransaction(
            @RequestBody TransactionRequest request) {

        Transaction result =
                transactionService.performTransaction(request);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }
}