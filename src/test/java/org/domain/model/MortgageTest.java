package org.domain.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class MortgageTest {


    @Test
    void createMortgage() {
        Mortgage mortgage = new Mortgage(new BigDecimal("10.2"),
                new BigDecimal("7"), 12, LocalDate.of(2026, 12, 21));
        assertNotNull(mortgage);
        assertEquals(new BigDecimal("10.2"), mortgage.getLoanAmount());
        assertEquals(new BigDecimal("7"), mortgage.getAnnualInterestRate());
        assertEquals(12, mortgage.getTermMonths());
        assertEquals(LocalDate.of(2026, 12, 21), mortgage.getFirstPaymentDate());
    }

    @Test
    void loanAmountNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Mortgage(
                        null,
                        BigDecimal.valueOf(7),
                        12,
                        LocalDate.of(2026, 12, 21)
                )
        );
    }

    @Test
    void loanAmountZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Mortgage(
                        BigDecimal.valueOf(0),
                        BigDecimal.valueOf(7),
                        12,
                        LocalDate.of(2026, 12, 21)
                )
        );
    }

    @Test
    void createMortgageNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Mortgage(
                        BigDecimal.valueOf(-15),
                        BigDecimal.valueOf(7),
                        12,
                        LocalDate.of(2026, 12, 21)
                )
        );
    }

    @Test
    void interestRateNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Mortgage(
                        BigDecimal.valueOf(15),
                        null,
                        12,
                        LocalDate.of(2026, 12, 21)
                )
        );
    }

    @Test
    void interestRateZero() {
        Mortgage mortgage = new Mortgage(BigDecimal.valueOf(15),
                BigDecimal.valueOf(0), 12, LocalDate.of(2026, 12, 21));
        assertNotNull(mortgage);
        assertEquals(new BigDecimal("0"), mortgage.getAnnualInterestRate());
    }

    @Test
    void interestRateNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Mortgage(
                        BigDecimal.valueOf(15),
                        BigDecimal.valueOf(-15),
                        12,
                        LocalDate.of(2026, 12, 21)
                )
        );
    }

    @Test
    void loanTermZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Mortgage(
                        BigDecimal.valueOf(15),
                        BigDecimal.valueOf(15),
                        0,
                        LocalDate.of(2026, 12, 21)
                )
        );
    }

    @Test
    void loanTermNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Mortgage(
                        BigDecimal.valueOf(15),
                        BigDecimal.valueOf(15),
                        -12,
                        LocalDate.of(2026, 12, 21)
                )
        );
    }

    @Test
    void dateFirstPaymentNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Mortgage(
                        BigDecimal.valueOf(15),
                        BigDecimal.valueOf(15),
                        12,
                        null
                )
        );
    }
}
