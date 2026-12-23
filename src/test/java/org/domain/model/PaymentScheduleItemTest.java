package org.domain.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentScheduleItemTest {

    @Test
    void createdPaymentScheduleItem() {
        PaymentScheduleItem paymentScheduleItem = new PaymentScheduleItem(1,
                LocalDate.of(2026,12,23), new BigDecimal("3"),
                new BigDecimal("2"),new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("5"));
        assertNotNull(paymentScheduleItem);
        assertEquals(1, paymentScheduleItem.getPaymentNumber());
        assertEquals(LocalDate.of(2026,12,23), paymentScheduleItem.getPaymentDate());
        assertEquals(new BigDecimal("3"), paymentScheduleItem.getRegularPayment());
        assertEquals(new BigDecimal("2"), paymentScheduleItem.getInterestAmount());
        assertEquals(new BigDecimal("1"), paymentScheduleItem.getPrincipalPayment());
        assertEquals(new BigDecimal("4"), paymentScheduleItem.getEarlyRepaymentAmount());
        assertEquals(new BigDecimal("5"), paymentScheduleItem.getOutstandingBalance());
    }

    @Test
    void paymentNumberNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(-1,
                        LocalDate.of(2026,12,23), new BigDecimal("3"),
                        new BigDecimal("2"),new BigDecimal("1"), new BigDecimal("4"),
                        new BigDecimal("5"))
        );
    }

    @Test
    void paymentNumberZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(0,
                        LocalDate.of(2026,12,23), new BigDecimal("3"),
                        new BigDecimal("2"),new BigDecimal("1"), new BigDecimal("4"),
                        new BigDecimal("5"))
        );
    }

    @Test
    void paymentDateNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        null, new BigDecimal("3"),
                        new BigDecimal("2"),new BigDecimal("1"), new BigDecimal("4"),
                        new BigDecimal("5"))
        );
    }

    @Test
    void regularPaymentNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        LocalDate.of(2026,12,23), null,
                        new BigDecimal("2"),new BigDecimal("3"), new BigDecimal("4"),
                        new BigDecimal("5"))
        );
    }

    @Test
    void regularPaymentNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        LocalDate.of(2026,12,23), new BigDecimal("-1"),
                        new BigDecimal("2"),new BigDecimal("3"), new BigDecimal("4"),
                        new BigDecimal("5"))
        );
    }

    @Test
    void interestAmountNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        LocalDate.of(2026,12,23), new BigDecimal("3"),
                        null,new BigDecimal("1"), new BigDecimal("4"),
                        new BigDecimal("5"))
        );
    }

    @Test
    void interestAmountNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        LocalDate.of(2026,12,23), new BigDecimal("3"),
                        new BigDecimal("-2"),new BigDecimal("1"), new BigDecimal("4"),
                        new BigDecimal("5"))
        );
    }

    @Test
    void principalPaymentNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        LocalDate.of(2026,12,23), new BigDecimal("3"),
                        new BigDecimal("2"),null, new BigDecimal("4"),
                        new BigDecimal("5"))
        );
    }

    @Test
    void principalPaymentNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        LocalDate.of(2026,12,23), new BigDecimal("3"),
                        new BigDecimal("2"),new BigDecimal("-1"), new BigDecimal("4"),
                        new BigDecimal("5"))
        );
    }

    @Test
    void earlyRepaymentAmountNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        LocalDate.of(2026,12,23), new BigDecimal("3"),
                        new BigDecimal("2"),new BigDecimal("1"), null,
                        new BigDecimal("5"))
        );
    }

    @Test
    void earlyRepaymentAmountNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        LocalDate.of(2026,12,23), new BigDecimal("3"),
                        new BigDecimal("2"),new BigDecimal("1"), new BigDecimal("-4"),
                        new BigDecimal("5"))
        );
    }

    @Test
    void outstandingBalanceNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        LocalDate.of(2026,12,23), new BigDecimal("3"),
                        new BigDecimal("2"),new BigDecimal("1"), new BigDecimal("4"),
                        null)
        );
    }

    @Test
    void outstandingBalanceNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        LocalDate.of(2026,12,23), new BigDecimal("3"),
                        new BigDecimal("2"),new BigDecimal("1"), new BigDecimal("4"),
                        new BigDecimal("-5"))
        );
    }

    @Test
    void incorrectRegularPayment() {
        assertThrows(IllegalArgumentException.class,
                () -> new PaymentScheduleItem(1,
                        LocalDate.of(2026,12,23), new BigDecimal("3"),
                        new BigDecimal("1"),new BigDecimal("1"), new BigDecimal("4"),
                        new BigDecimal("5"))
        );
    }

    @Test
    void interestAmountZero() {
        PaymentScheduleItem paymentScheduleItem = new PaymentScheduleItem(1,
                LocalDate.of(2026,12,23), new BigDecimal("1"),
                new BigDecimal("0"),new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("5"));
        assertNotNull(paymentScheduleItem);
        assertEquals(1, paymentScheduleItem.getPaymentNumber());
        assertEquals(LocalDate.of(2026,12,23), paymentScheduleItem.getPaymentDate());
        assertEquals(new BigDecimal("1"), paymentScheduleItem.getRegularPayment());
        assertEquals(new BigDecimal("0"), paymentScheduleItem.getInterestAmount());
        assertEquals(new BigDecimal("1"), paymentScheduleItem.getPrincipalPayment());
        assertEquals(new BigDecimal("4"), paymentScheduleItem.getEarlyRepaymentAmount());
        assertEquals(new BigDecimal("5"), paymentScheduleItem.getOutstandingBalance());
    }

    @Test
    void earlyRepaymentAmountZero() {
        PaymentScheduleItem paymentScheduleItem = new PaymentScheduleItem(1,
                LocalDate.of(2026,12,23), new BigDecimal("3"),
                new BigDecimal("2"),new BigDecimal("1"), new BigDecimal("0"),
                new BigDecimal("5"));
        assertNotNull(paymentScheduleItem);
        assertEquals(1, paymentScheduleItem.getPaymentNumber());
        assertEquals(LocalDate.of(2026,12,23), paymentScheduleItem.getPaymentDate());
        assertEquals(new BigDecimal("3"), paymentScheduleItem.getRegularPayment());
        assertEquals(new BigDecimal("2"), paymentScheduleItem.getInterestAmount());
        assertEquals(new BigDecimal("1"), paymentScheduleItem.getPrincipalPayment());
        assertEquals(new BigDecimal("0"), paymentScheduleItem.getEarlyRepaymentAmount());
        assertEquals(new BigDecimal("5"), paymentScheduleItem.getOutstandingBalance());
    }

    @Test
    void outstandingBalanceZero() {
        PaymentScheduleItem paymentScheduleItem = new PaymentScheduleItem(1,
                LocalDate.of(2026,12,23), new BigDecimal("3"),
                new BigDecimal("2"),new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("0"));
        assertNotNull(paymentScheduleItem);
        assertEquals(1, paymentScheduleItem.getPaymentNumber());
        assertEquals(LocalDate.of(2026,12,23), paymentScheduleItem.getPaymentDate());
        assertEquals(new BigDecimal("3"), paymentScheduleItem.getRegularPayment());
        assertEquals(new BigDecimal("2"), paymentScheduleItem.getInterestAmount());
        assertEquals(new BigDecimal("1"), paymentScheduleItem.getPrincipalPayment());
        assertEquals(new BigDecimal("4"), paymentScheduleItem.getEarlyRepaymentAmount());
        assertEquals(new BigDecimal("0"), paymentScheduleItem.getOutstandingBalance());
    }
}
