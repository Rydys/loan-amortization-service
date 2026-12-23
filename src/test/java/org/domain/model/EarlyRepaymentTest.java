package org.domain.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.domain.model.EarlyRepaymentStrategy.*;
import static org.junit.jupiter.api.Assertions.*;

public class EarlyRepaymentTest {

    @Test
    void createdEarlyRepayment() {
        EarlyRepayment earlyRepayment = new EarlyRepayment(LocalDate.of(2026, 12,
                23), new BigDecimal("1000000"), REDUCE_PAYMENT);
        assertNotNull(earlyRepayment);
        assertEquals(LocalDate.of(2026, 12, 23), earlyRepayment.getRepaymentDate());
        assertEquals(new BigDecimal("1000000"), earlyRepayment.getAmount());
        assertEquals(REDUCE_PAYMENT, earlyRepayment.getStrategy());
    }

    @Test
    void createdEarlyRepaymentTerm() {
        EarlyRepayment earlyRepayment = new EarlyRepayment(LocalDate.of(2026, 12,
                23), new BigDecimal("1000000"), REDUCE_TERM);
        assertNotNull(earlyRepayment);
        assertEquals(LocalDate.of(2026, 12, 23), earlyRepayment.getRepaymentDate());
        assertEquals(new BigDecimal("1000000"), earlyRepayment.getAmount());
        assertEquals(REDUCE_TERM, earlyRepayment.getStrategy());
    }

    @Test
    void repaymentDateNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EarlyRepayment(null,
                        new BigDecimal("1000000"), REDUCE_PAYMENT)
        );
    }

    @Test
    void repaymentAmountNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EarlyRepayment(LocalDate.of(2026, 12, 23),
                        null, REDUCE_PAYMENT)
        );
    }

    @Test
    void repaymentAmountZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EarlyRepayment(LocalDate.of(2026, 12, 23),
                        new BigDecimal("0"), REDUCE_PAYMENT)
        );
    }

    @Test
    void repaymentAmountNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EarlyRepayment(LocalDate.of(2026, 12, 23),
                        new BigDecimal("-12"), REDUCE_PAYMENT)
        );
    }

    @Test
    void strategyNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EarlyRepayment(LocalDate.of(2026, 12, 23),
                        new BigDecimal("12"), null)
        );
    }
}
