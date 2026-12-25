package org.domain.calculator;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class AnnuityCalculator {
    private static final MathContext MC =
            new MathContext(20, RoundingMode.HALF_UP);
    public BigDecimal calculateMonthlyPayment(BigDecimal loanAmount,
                                              BigDecimal annualInterestRate,
                                              int termMonths) {
        if (loanAmount == null) {
            throw new IllegalArgumentException("Сумма ипотеки не может быть null");
        } else if (loanAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма ипотеки должна быть больше 0");
        }
        if (annualInterestRate == null) {
            throw new IllegalArgumentException("Процентная ставка не может быть null");
        } else if (annualInterestRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Процентная ставка не может быть отрицательной");
        }
        if (termMonths <= 0) {
            throw new IllegalArgumentException("Срок ипотеки должен быть больше 0");
        }
        if (annualInterestRate.compareTo(BigDecimal.ZERO) == 0) {
            return loanAmount.divide(new BigDecimal(termMonths), 2,
                    RoundingMode.HALF_UP);
        }
        BigDecimal monthlyRate = annualInterestRate.divide(new BigDecimal("1200"), MC);
        BigDecimal factor = monthlyRate.add(BigDecimal.ONE).pow(termMonths);
        return loanAmount.multiply(
                        monthlyRate.multiply(factor)
                        .divide(factor
                                .subtract(BigDecimal.ONE), MC))
                .setScale(2, RoundingMode.HALF_UP);
    }

}
