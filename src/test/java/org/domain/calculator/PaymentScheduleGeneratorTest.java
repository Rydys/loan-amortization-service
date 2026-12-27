package org.domain.calculator;

import org.domain.model.Mortgage;
import org.domain.model.PaymentSchedule;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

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
}
