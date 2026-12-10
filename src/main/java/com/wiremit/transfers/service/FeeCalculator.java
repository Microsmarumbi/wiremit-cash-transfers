package com.wiremit.transfers.service;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class FeeCalculator {

    private static final BigDecimal FEE_RATE =
            new BigDecimal("0.03");

    private static final BigDecimal MINIMUM_FEE =
            new BigDecimal("2.00");

    public BigDecimal calculateFee(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero"
            );
        }

        BigDecimal calculatedFee = amount
                .multiply(FEE_RATE)
                .setScale(2, RoundingMode.HALF_UP);

        if (calculatedFee.compareTo(MINIMUM_FEE) < 0) {
            return MINIMUM_FEE;
        }

        return calculatedFee;
    }
}

