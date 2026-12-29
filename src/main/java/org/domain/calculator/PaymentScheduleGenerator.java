package org.domain.calculator;

import org.domain.model.Mortgage;
import org.domain.model.PaymentSchedule;
import org.domain.model.PaymentScheduleItem;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.LocalDate;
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

    public List<PaymentScheduleItem> generateRemainingItems(BigDecimal outstandingBalance,
                                                            BigDecimal annualInterestRate,
                                                            BigDecimal regularPayment,
                                                            int remainingMonths,
                                                            LocalDate nextPaymentDate,
                                                            int nextPaymentNumber) {
        if (outstandingBalance == null) {
            throw new IllegalArgumentException("Остаток баланса не может быть null");
        } else if (outstandingBalance.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Остаток баланса должен быть больше нуля");
        }
        if (annualInterestRate == null) {
            throw new IllegalArgumentException("Процентная ставка не может быть null");
        } else if (annualInterestRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Процентная ставка не может быть отрицательной");
        }
        if (regularPayment == null) {
            throw new IllegalArgumentException("Регулярный платеж не может быть null");
        } else if (regularPayment.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Регулярный платеж должен быть больше нуля");
        }
        if (remainingMonths <= 0) {
            throw new IllegalArgumentException("Остаток месяцев должен быть больше нуля");
        }
        if (nextPaymentDate == null) {
            throw new IllegalArgumentException("Следующая дата платежа не может быть null");
        }
        if (nextPaymentNumber <= 0) {
            throw new IllegalArgumentException("Следующий номер платежа должен быть больше нуля");
        }
        BigDecimal monthlyRate = annualInterestRate.divide(new BigDecimal("1200"),
                new MathContext(20, RoundingMode.HALF_UP));

        List<PaymentScheduleItem> items = new ArrayList<>();
        for (int offset = 0; offset <= remainingMonths - 1; offset++) {
            BigDecimal actualPayment = regularPayment;
            BigDecimal interestAmount = outstandingBalance.multiply(monthlyRate);
            interestAmount = interestAmount.setScale(2, RoundingMode.HALF_UP);
            if (offset == remainingMonths - 1) {
                actualPayment = outstandingBalance.add(interestAmount);
            } else if ((outstandingBalance.add(interestAmount)).compareTo(regularPayment) <= 0) {
                actualPayment = outstandingBalance.add(interestAmount);
            }
            if (regularPayment.compareTo(interestAmount) <= 0) {
                throw new IllegalArgumentException("Платеж не может быть меньше начисленных процентов");
            }
            BigDecimal principalPayment = actualPayment.subtract(interestAmount);
            outstandingBalance = outstandingBalance.subtract(principalPayment);
            outstandingBalance = outstandingBalance.setScale(2, RoundingMode.HALF_UP);
            items.add(new PaymentScheduleItem(nextPaymentNumber + offset,
                    nextPaymentDate.plusMonths(offset),
                    actualPayment, interestAmount, principalPayment, BigDecimal.ZERO, outstandingBalance));
            if (outstandingBalance.compareTo(BigDecimal.ZERO) == 0) {
                break;
            }
        }
        return items;
    }
}
