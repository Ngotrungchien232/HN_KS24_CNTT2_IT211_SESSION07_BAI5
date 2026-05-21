package com.session07_bai5.service;




import com.session07_bai5.dto.TransactionRequest;
import com.session07_bai5.model.Transaction;
import org.springframework.stereotype.Service;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TransactionService {

    // Chi co duy nhat logic nghiep vu cot loi
    // Khong co if, khong co try-catch, khong co log
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Transaction performTransaction(TransactionRequest request) {
        // Duy nhat 1 dong: luu giao dich
        return new Transaction(
                idGenerator.getAndIncrement(),
                request.getFromAddress(),
                request.getToAddress(),
                request.getAmount()
        );
    }
}
