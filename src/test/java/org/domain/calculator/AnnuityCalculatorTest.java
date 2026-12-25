package org.domain.calculator;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class AnnuityCalculatorTest {
    AnnuityCalculator annuityCalculator = new AnnuityCalculator();

    @Test
    void createdAnnuityCalculatorZeroPercent() {
        assertEquals(new BigDecimal("100000.00"), annuityCalculator.calculateMonthlyPayment(
                new BigDecimal("1200000"), BigDecimal.ZERO, 12));
    }

    @Test
    void createdAnnuityCalculatorNotZeroPercent() {
        assertEquals(new BigDecimal("55054.31"), annuityCalculator.calculateMonthlyPayment(
                new BigDecimal("5000000"), new BigDecimal("12"), 240));
    }

    @Test
    void calculateMonthlyPaymentWithFractionalInterestRate() {
        assertEquals(new BigDecimal("40279.66"), annuityCalculator.calculateMonthlyPayment(
                new BigDecimal("5000000"), new BigDecimal("7.5"), 240));
    }

    @Test
    void loanAmountNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> annuityCalculator.calculateMonthlyPayment(null,
                        new BigDecimal("12"), 240)
        );
    }

    @Test
    void loanAmountZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> annuityCalculator.calculateMonthlyPayment(BigDecimal.ZERO,
                        new BigDecimal("12"), 240)
        );
    }

    @Test
    void loanAmountNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> annuityCalculator.calculateMonthlyPayment(new BigDecimal("-12"),
                        new BigDecimal("12"), 240)
        );
    }

    @Test
    void annualInterestRateNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> annuityCalculator.calculateMonthlyPayment(new BigDecimal("5000000"),
                        null, 240)
        );
    }

    @Test
    void annualInterestRateNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> annuityCalculator.calculateMonthlyPayment(new BigDecimal("5000000"),
                        new BigDecimal("-12"), 240)
        );
    }

    @Test
    void termMonthsZero() {
        assertThrows(
          IllegalArgumentException.class,
                () -> annuityCalculator.calculateMonthlyPayment(new BigDecimal("5000000"),
                        new BigDecimal("12"), 0)
        );
    }

    @Test
    void termMonthsNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> annuityCalculator.calculateMonthlyPayment(new BigDecimal("5000000"),
                        new BigDecimal("12"), -12)
        );
    }
}
