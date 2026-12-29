package org.domain.calculator;

import org.domain.model.Mortgage;
import org.domain.model.PaymentSchedule;
import org.domain.model.PaymentScheduleItem;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentScheduleGeneratorTest {

    @Test
    void createdPaymentScheduleGeneratorZeroPercent() {
        PaymentSchedule paymentSchedule = new PaymentScheduleGenerator(
                new AnnuityCalculator()
        ).generate(new Mortgage(new BigDecimal("1200000"), BigDecimal.ZERO, 12,
                LocalDate.of(2026, 12, 27)));
        assertNotNull(paymentSchedule);
        assertEquals(LocalDate.of(2026, 12, 27), paymentSchedule.getItems().getFirst().getPaymentDate());
        assertEquals(LocalDate.of(2027, 11, 27), paymentSchedule.getItems().getLast().getPaymentDate());
        assertEquals(new BigDecimal("1100000.00"), paymentSchedule.getItems().getFirst().getOutstandingBalance());
        assertEquals(new BigDecimal("0.00"), paymentSchedule.getItems().getLast().getOutstandingBalance());
        assertEquals(new BigDecimal("0.00"), paymentSchedule.getItems().getFirst().getInterestAmount());
        assertEquals(new BigDecimal("100000.00"), paymentSchedule.getItems().getFirst().getPrincipalPayment());
        assertEquals(12, paymentSchedule.getItems().size());
    }

    @Test
    void createdPaymentScheduleGenerator() {
        PaymentSchedule paymentSchedule = new PaymentScheduleGenerator(
                new AnnuityCalculator()
        ).generate(new Mortgage(new BigDecimal("5000000"), new BigDecimal("12"), 240,
                LocalDate.of(2026, 12, 27)));
        assertNotNull(paymentSchedule);
        assertEquals(LocalDate.of(2026, 12, 27), paymentSchedule.getItems().getFirst().getPaymentDate());
        assertEquals(LocalDate.of(2027, 1, 27), paymentSchedule.getItems().get(1).getPaymentDate());
        assertEquals(LocalDate.of(2046, 11, 27), paymentSchedule.getItems().getLast().getPaymentDate());
        assertEquals(new BigDecimal("4994945.69"), paymentSchedule.getItems().getFirst().getOutstandingBalance());
        assertEquals(new BigDecimal("4989840.84"), paymentSchedule.getItems().get(1).getOutstandingBalance());
        assertEquals(new BigDecimal("0.00"), paymentSchedule.getItems().getLast().getOutstandingBalance());
        assertEquals(new BigDecimal("50000.00"), paymentSchedule.getItems().getFirst().getInterestAmount());
        assertEquals(new BigDecimal("545.06"), paymentSchedule.getItems().getLast().getInterestAmount());
        assertEquals(new BigDecimal("49949.46"), paymentSchedule.getItems().get(1).getInterestAmount());
        assertEquals(new BigDecimal("5054.31"), paymentSchedule.getItems().getFirst().getPrincipalPayment());
        assertEquals(new BigDecimal("5104.85"), paymentSchedule.getItems().get(1).getPrincipalPayment());
        assertEquals(new BigDecimal("54505.89"), paymentSchedule.getItems().getLast().getPrincipalPayment());
        assertEquals(new BigDecimal("55050.95"), paymentSchedule.getItems().getLast().getRegularPayment());
        assertEquals(240, paymentSchedule.getItems().size());
        assertEquals(new BigDecimal("8213031.04"), paymentSchedule.getTotalInterest());
        assertEquals(new BigDecimal("13213031.04"), paymentSchedule.getTotalPayment());
    }

    @Test
    void createdPaymentScheduleGeneratorOneMonth() {
        PaymentSchedule paymentSchedule = new PaymentScheduleGenerator(
                new AnnuityCalculator()
        ).generate(new Mortgage(new BigDecimal("100"), new BigDecimal("12"), 1,
                LocalDate.of(2026, 12, 27)));
        assertNotNull(paymentSchedule);
        assertEquals(LocalDate.of(2026, 12, 27), paymentSchedule.getItems().getFirst().getPaymentDate());
        assertEquals(LocalDate.of(2026, 12, 27), paymentSchedule.getItems().getLast().getPaymentDate());
        assertEquals(new BigDecimal("0.00"), paymentSchedule.getItems().getFirst().getOutstandingBalance());
        assertEquals(new BigDecimal("0.00"), paymentSchedule.getItems().getLast().getOutstandingBalance());
        assertEquals(new BigDecimal("1.00"), paymentSchedule.getItems().getFirst().getInterestAmount());
        assertEquals(new BigDecimal("100.00"), paymentSchedule.getItems().getFirst().getPrincipalPayment());
        assertEquals(1, paymentSchedule.getItems().size());
        assertEquals(new BigDecimal("101.00"), paymentSchedule.getItems().getFirst().getRegularPayment());
    }

    @Test
    void mortgageNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator()).generate(null)
        );
    }

    @Test
    void annuityCalculatorNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(null)
        );
    }

    @Test
    void createdGenerateRemainingItems() {
        List<PaymentScheduleItem> paymentSchedule = new PaymentScheduleGenerator(
                new AnnuityCalculator()
        ).generateRemainingItems(new BigDecimal("4000000"), new BigDecimal("12"),
                new BigDecimal("55054.31"), 180, LocalDate.of(2032, 1, 28),
                61);
        assertNotNull(paymentSchedule);
        assertEquals(LocalDate.of(2032, 1, 28), paymentSchedule.getFirst().getPaymentDate());
        assertEquals(LocalDate.of(2032, 2, 28), paymentSchedule.get(1).getPaymentDate());
        assertEquals(LocalDate.of(2042, 11, 28), paymentSchedule.getLast().getPaymentDate());
        assertEquals(new BigDecimal("3984945.69"), paymentSchedule.getFirst().getOutstandingBalance());
        assertEquals(new BigDecimal("3969740.84"), paymentSchedule.get(1).getOutstandingBalance());
        assertEquals(new BigDecimal("0.00"), paymentSchedule.getLast().getOutstandingBalance());
        assertEquals(new BigDecimal("40000.00"), paymentSchedule.getFirst().getInterestAmount());
        assertEquals(new BigDecimal("171.11"), paymentSchedule.getLast().getInterestAmount());
        assertEquals(new BigDecimal("39849.46"), paymentSchedule.get(1).getInterestAmount());
        assertEquals(new BigDecimal("15054.31"), paymentSchedule.getFirst().getPrincipalPayment());
        assertEquals(new BigDecimal("15204.85"), paymentSchedule.get(1).getPrincipalPayment());
        assertEquals(new BigDecimal("17110.71"), paymentSchedule.getLast().getPrincipalPayment());
        assertEquals(new BigDecimal("17281.82"), paymentSchedule.getLast().getRegularPayment());
        assertEquals(new BigDecimal("55054.31"), paymentSchedule.get(15).getRegularPayment());
        assertEquals(131, paymentSchedule.size());
        assertEquals(61, paymentSchedule.getFirst().getPaymentNumber());
        assertEquals(62, paymentSchedule.get(1).getPaymentNumber());
        assertEquals(191, paymentSchedule.getLast().getPaymentNumber());
    }

    @Test
    void createdGenerateRemainingItemsZeroPercent() {
        List<PaymentScheduleItem> paymentSchedule = new PaymentScheduleGenerator(
                new AnnuityCalculator()
        ).generateRemainingItems(new BigDecimal("1200000"), BigDecimal.ZERO,new BigDecimal("100000"),
                12, LocalDate.of(2032, 1, 28),
                13);
        assertNotNull(paymentSchedule);
        assertEquals(LocalDate.of(2032, 1, 28), paymentSchedule.getFirst().getPaymentDate());
        assertEquals(LocalDate.of(2032, 12, 28), paymentSchedule.getLast().getPaymentDate());
        assertEquals(new BigDecimal("1100000.00"), paymentSchedule.getFirst().getOutstandingBalance());
        assertEquals(new BigDecimal("0.00"), paymentSchedule.getLast().getOutstandingBalance());
        assertEquals(new BigDecimal("0.00"), paymentSchedule.getFirst().getInterestAmount());
        assertEquals(new BigDecimal("100000.00"), paymentSchedule.getFirst().getPrincipalPayment());
        assertEquals(12, paymentSchedule.size());
    }

    @Test
    void generateRemainingItemsPaymentAdjustment() {
        List<PaymentScheduleItem> paymentSchedule = new PaymentScheduleGenerator(
                new AnnuityCalculator()
        ).generateRemainingItems(new BigDecimal("1000"), new BigDecimal("12"), new BigDecimal("100"),
                2, LocalDate.of(2032, 1, 28),
                13);
        assertNotNull(paymentSchedule);
        assertEquals(new BigDecimal("910.00"), paymentSchedule.getFirst().getOutstandingBalance());
        assertEquals(new BigDecimal("0.00"), paymentSchedule.getLast().getOutstandingBalance());
        assertEquals(new BigDecimal("10.00"), paymentSchedule.getFirst().getInterestAmount());
        assertEquals(new BigDecimal("9.10"), paymentSchedule.getLast().getInterestAmount());
        assertEquals(new BigDecimal("90.00"), paymentSchedule.getFirst().getPrincipalPayment());
        assertEquals(new BigDecimal("910.00"), paymentSchedule.getLast().getPrincipalPayment());
        assertEquals(2, paymentSchedule.size());
    }

    @Test
    void outstandingBalanceNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(null, new BigDecimal("12"),
                                new BigDecimal("55054.31"), 180,
                                LocalDate.of(2032, 1, 28), 61)
        );
    }

    @Test
    void outstandingBalanceZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(BigDecimal.ZERO, new BigDecimal("12"),
                                new BigDecimal("55054.31"), 180,
                                LocalDate.of(2032, 1, 28), 61)
        );
    }

    @Test
    void outstandingBalanceNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(new BigDecimal("-12.00"), new BigDecimal("12"),
                                new BigDecimal("55054.31"), 180,
                                LocalDate.of(2032, 1, 28), 61)
        );
    }

    @Test
    void annualInterestRateNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(new BigDecimal("4000000"), null,
                                new BigDecimal("55054.31"), 180,
                                LocalDate.of(2032, 1, 28), 61)
        );
    }

    @Test
    void annualInterestRateNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(new BigDecimal("4000000"), new BigDecimal("-12"),
                                new BigDecimal("55054.31"), 180,
                                LocalDate.of(2032, 1, 28), 61)
        );
    }

    @Test
    void regularPaymentNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(new BigDecimal("4000000"), new BigDecimal("12"),
                                null, 180,
                                LocalDate.of(2032, 1, 28), 61)
        );
    }

    @Test
    void regularPaymentZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(new BigDecimal("4000000"), new BigDecimal("12"),
                                BigDecimal.ZERO, 180,
                                LocalDate.of(2032, 1, 28), 61)
        );
    }

    @Test
    void regularPaymentNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(new BigDecimal("4000000"), new BigDecimal("12"),
                                new BigDecimal("-55054.31"), 180,
                                LocalDate.of(2032, 1, 28), 61)
        );
    }

    @Test
    void remainingMonthsZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(new BigDecimal("4000000"), new BigDecimal("12"),
                                new BigDecimal("55054.31"), 0,
                                LocalDate.of(2032, 1, 28), 61)
        );
    }

    @Test
    void remainingMonthsNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(new BigDecimal("4000000"), new BigDecimal("12"),
                                new BigDecimal("55054.31"), -180,
                                LocalDate.of(2032, 1, 28), 61)
        );
    }

    @Test
    void nextPaymentDateNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(new BigDecimal("4000000"), new BigDecimal("12"),
                                new BigDecimal("55054.31"), 180,
                                null, 61)
        );
    }

    @Test
    void nextPaymentNumberZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(new BigDecimal("4000000"), new BigDecimal("12"),
                                new BigDecimal("55054.31"), 180,
                                LocalDate.of(2032, 1, 28), 0)
        );
    }

    @Test
    void nextPaymentNumberNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PaymentScheduleGenerator(new AnnuityCalculator())
                        .generateRemainingItems(new BigDecimal("4000000"), new BigDecimal("12"),
                                new BigDecimal("55054.31"), 180,
                                LocalDate.of(2032, 1, 28), -61)
        );
    }
}
