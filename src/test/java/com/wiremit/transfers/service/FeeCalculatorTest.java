package com.wiremit.transfers.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FeeCalculatorTest {

    private final FeeCalculator feeCalculator = new FeeCalculator();

    @Test
    void shouldCalculateMinimumFeeForAmountOf10() {
        assertEquals(
                new BigDecimal("2.00"),
                feeCalculator.calculateFee(new BigDecimal("10.00"))
        );
    }

    @Test
    void shouldCalculateMinimumFeeForAmountOf50() {
        assertEquals(
                new BigDecimal("2.00"),
                feeCalculator.calculateFee(new BigDecimal("50.00"))
        );
    }

    @Test
    void shouldCalculateMinimumFeeForAmountOf66Point67() {
        assertEquals(
                new BigDecimal("2.00"),
                feeCalculator.calculateFee(new BigDecimal("66.67"))
        );
    }

    @Test
    void shouldCalculateThreePercentFeeForAmountOf100() {
        assertEquals(
                new BigDecimal("3.00"),
                feeCalculator.calculateFee(new BigDecimal("100.00"))
        );
    }

    @Test
    void shouldCalculateThreePercentFeeForAmountOf1000() {
        assertEquals(
                new BigDecimal("30.00"),
                feeCalculator.calculateFee(new BigDecimal("1000.00"))
        );
    }

    @Test
    void shouldRejectNullAmount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feeCalculator.calculateFee(null)
        );
    }

    @Test
    void shouldRejectZeroAmount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feeCalculator.calculateFee(new BigDecimal("0.00"))
        );
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feeCalculator.calculateFee(new BigDecimal("-10.00"))
        );
    }
}