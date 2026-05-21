package com.session07_bai5.aspect;


import com.session07_bai5.dto.TransactionRequest;
import com.session07_bai5.exception.HighRiskException;
import com.session07_bai5.exception.InvalidAddressException;
import com.session07_bai5.exception.InvalidAmountException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Aspect
@Component
public class TransactionGuardAspect {

    private static final double HIGH_RISK_THRESHOLD = 10_000.0;
    private static final int MIN_ADDRESS_LENGTH = 5;

    // @Around: kiem tra truoc, cho chay, ghi log sau
    @Around("execution(* com.example.transaction.service.*.*(..))")
    public Object guardTransaction(ProceedingJoinPoint joinPoint)
            throws Throwable {

        // Lay TransactionRequest tu tham so
        TransactionRequest request =
                (TransactionRequest) joinPoint.getArgs()[0];

        String methodName = joinPoint.getSignature().getName();

        System.out.println("GUARD: Bat dau kiem soat giao dich...");
        System.out.println("GUARD: Tu vi    : " + request.getFromAddress());
        System.out.println("GUARD: Den vi   : " + request.getToAddress());
        System.out.println("GUARD: So tien  : " + request.getAmount() + " USD");

        // Kiem tra 1: So tien am hoac bang 0
        if (request.getAmount() <= 0) {
            System.out.println("GUARD: So tien am - tu choi giao dich");
            throw new InvalidAmountException(request.getAmount());
        }

        // Kiem tra 2: Dia chi vi qua ngan
        if (request.getToAddress() == null
                || request.getToAddress().length() < MIN_ADDRESS_LENGTH) {
            System.out.println("GUARD: Dia chi vi qua ngan - tu choi");
            throw new InvalidAddressException(
                    request.getToAddress() == null ? "" : request.getToAddress()
            );
        }

        // Kiem tra 3: Giao dich rui ro cao > 10,000 USD
        if (request.getAmount() > HIGH_RISK_THRESHOLD) {
            System.out.println("GUARD: Giao dich vuot nguong 10,000 USD - chan lai");
            throw new HighRiskException(request.getAmount());
        }

        System.out.println("GUARD: Tat ca kiem tra qua - cho phep giao dich");

        // Cho phep Service chay
        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long elapsed = System.currentTimeMillis() - startTime;

        System.out.println("GUARD: Giao dich hoan thanh trong " + elapsed + "ms");
        System.out.println("GUARD: Ket thuc kiem soat");

        return result;
    }

    // @AfterThrowing: ghi audit log khi co bat ky loi nao
    @AfterThrowing(
            pointcut = "execution(* com.example.transaction.service.*.*(..))",
            throwing = "ex"
    )
    public void auditException(Exception ex) {
        System.out.println("=== AUDIT LOG NOI BO ===");
        System.out.println("Thoi gian: " + LocalDateTime.now());
        System.out.println("Loai loi : " + ex.getClass().getSimpleName());
        System.out.println("Chi tiet : " + ex.getMessage());
        System.out.println("=== KET THUC AUDIT ===");
    }
}
