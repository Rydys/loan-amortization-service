package org.domain.calculator;

import org.domain.model.Mortgage;
import org.domain.model.PaymentSchedule;
import org.domain.model.PaymentScheduleItem;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class PaymentScheduleGenerator {

    private final AnnuityCalculator annuityCalculator;

    public PaymentScheduleGenerator(AnnuityCalculator annuityCalculator) {
        if (annuityCalculator == null) {
            throw new IllegalArgumentException("AnnuityCalculator не может быть null");
        }
        this.annuityCalculator = annuityCalculator;
    }

    public PaymentSchedule generate(Mortgage mortgage) {
        if (mortgage == null) {
            throw new IllegalArgumentException("Mortgage не может быть равен null");
        }
        BigDecimal regularPayment = annuityCalculator.calculateMonthlyPayment(mortgage.getLoanAmount(),
                mortgage.getAnnualInterestRate(), mortgage.getTermMonths());
        BigDecimal monthlyRate = mortgage.getAnnualInterestRate().divide(new BigDecimal("1200"),
                new MathContext(20, RoundingMode.HALF_UP));
        BigDecimal outstandingBalance = mortgage.getLoanAmount();

        List<PaymentScheduleItem> items = new ArrayList<>();
        for (int paymentNumber = 1; paymentNumber <= mortgage.getTermMonths(); paymentNumber++) {
            BigDecimal actualPayment = regularPayment;
            BigDecimal interestAmount = outstandingBalance.multiply(monthlyRate);
            interestAmount = interestAmount.setScale(2, RoundingMode.HALF_UP);
            if (paymentNumber == mortgage.getTermMonths()) {
                actualPayment = outstandingBalance.add(interestAmount);
            } else if ((outstandingBalance.add(interestAmount)).compareTo(regularPayment) <= 0) {
                actualPayment = outstandingBalance.add(interestAmount);
            }
            BigDecimal principalPayment = actualPayment.subtract(interestAmount);
            outstandingBalance = outstandingBalance.subtract(principalPayment);
            outstandingBalance = outstandingBalance.setScale(2, RoundingMode.HALF_UP);
            items.add(new PaymentScheduleItem(paymentNumber,
                    mortgage.getFirstPaymentDate().plusMonths(paymentNumber - 1),
                    actualPayment, interestAmount, principalPayment, BigDecimal.ZERO, outstandingBalance));
            if (outstandingBalance.compareTo(BigDecimal.ZERO) == 0) {
                break;
            }
        }
        return new PaymentSchedule(items);
    }
}
