package org.domain.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentScheduleTest {

    @Test
    void createdPaymentSchedule() {
        List<PaymentScheduleItem> paymentScheduleItems = new ArrayList<>();
        paymentScheduleItems.add(new PaymentScheduleItem(1,
                LocalDate.of(2026, 12, 24), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("4")));
        paymentScheduleItems.add(new PaymentScheduleItem(2,
                LocalDate.of(2026, 12, 26), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("0")));
        PaymentSchedule paymentSchedule = new PaymentSchedule(paymentScheduleItems);
        assertNotNull(paymentSchedule);
        assertEquals(new BigDecimal("14"), paymentSchedule.getTotalPayment());
        assertEquals(new BigDecimal("4"), paymentSchedule.getTotalInterest());
        assertEquals(paymentScheduleItems, paymentSchedule.getItems());
        assertEquals(LocalDate.of(2026, 12, 26), paymentSchedule.getPayoffDate());
    }

    @Test
    void paymentScheduleItemNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentSchedule(null)
        );
    }

    @Test
    void paymentScheduleItemZero() {
        List<PaymentScheduleItem> paymentScheduleItems = new ArrayList<>();
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentSchedule(paymentScheduleItems)
        );
    }

    @Test
    void nullElementInList() {
        List<PaymentScheduleItem> paymentScheduleItems = new ArrayList<>();
        paymentScheduleItems.add(null);
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentSchedule(paymentScheduleItems)
        );
    }

    @Test
    void incorrectOfNumber() {
        List<PaymentScheduleItem> paymentScheduleItems = new ArrayList<>();
        paymentScheduleItems.add(new PaymentScheduleItem(1,
                LocalDate.of(2026, 12, 24), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("5")));
        paymentScheduleItems.add(new PaymentScheduleItem(2,
                LocalDate.of(2026, 12, 25), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("5")));
        paymentScheduleItems.add(new PaymentScheduleItem(1,
                LocalDate.of(2026, 12, 26), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("5")));
        paymentScheduleItems.add(new PaymentScheduleItem(4,
                LocalDate.of(2026, 12, 27), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("3"),
                new BigDecimal("0")));

        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentSchedule(paymentScheduleItems)
        );
    }

    @Test
    void incorrectOfDate() {
        List<PaymentScheduleItem> paymentScheduleItems = new ArrayList<>();
        paymentScheduleItems.add(new PaymentScheduleItem(1,
                LocalDate.of(2026, 12, 24), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("5")));
        paymentScheduleItems.add(new PaymentScheduleItem(2,
                LocalDate.of(2026, 12, 25), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("5")));
        paymentScheduleItems.add(new PaymentScheduleItem(3,
                LocalDate.of(2026, 11, 26), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("5")));
        paymentScheduleItems.add(new PaymentScheduleItem(4,
                LocalDate.of(2026, 12, 27), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("0"),
                new BigDecimal("0")));

        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentSchedule(paymentScheduleItems)
        );
    }

    @Test
    void changePaymentSchedule() {
        List<PaymentScheduleItem> paymentScheduleItems = new ArrayList<>();
        paymentScheduleItems.add(new PaymentScheduleItem(1,
                LocalDate.of(2026, 12, 24), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("0")));
        PaymentSchedule paymentSchedule = new PaymentSchedule(paymentScheduleItems);
        paymentScheduleItems.add(new PaymentScheduleItem(2,
                LocalDate.of(2026, 12, 25), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("0")));
        assertNotNull(paymentSchedule);
        assertEquals(new BigDecimal("7"), paymentSchedule.getTotalPayment());
        assertEquals(new BigDecimal("2"), paymentSchedule.getTotalInterest());
        assertEquals(1, paymentSchedule.getItems().size());
        assertEquals(2, paymentScheduleItems.size());
        assertEquals(LocalDate.of(2026, 12, 24), paymentSchedule.getPayoffDate());
    }

    @Test
    void changePaymentScheduleTwo() {
        List<PaymentScheduleItem> paymentScheduleItems = new ArrayList<>();
        paymentScheduleItems.add(new PaymentScheduleItem(1,
                LocalDate.of(2026, 12, 24), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("0")));
        PaymentSchedule paymentSchedule = new PaymentSchedule(paymentScheduleItems);
        assertThrows(
                UnsupportedOperationException.class,
                () -> paymentSchedule.getItems().add(new PaymentScheduleItem(2,
                        LocalDate.of(2026, 12, 25), new BigDecimal("3"),
                        new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                        new BigDecimal("0")))
        );
    }

    @Test
    void nonZeroRemainder() {
        List<PaymentScheduleItem> paymentScheduleItems = new ArrayList<>();
        paymentScheduleItems.add(new PaymentScheduleItem(1,
                LocalDate.of(2026, 12, 24), new BigDecimal("3"),
                new BigDecimal("2"), new BigDecimal("1"), new BigDecimal("4"),
                new BigDecimal("5")));
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentSchedule(paymentScheduleItems)
        );
    }
}
