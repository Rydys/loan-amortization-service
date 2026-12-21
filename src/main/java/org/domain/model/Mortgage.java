package org.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Mortgage {
    private final BigDecimal loanAmount;
    private final BigDecimal annualInterestRate;
    private final int termMonths;
    private final LocalDate firstPaymentDate;

    public Mortgage(BigDecimal loanAmount, BigDecimal annualInterestRate, int termMonths, LocalDate firstPaymentDate) {
        if (loanAmount == null) {
            throw new IllegalArgumentException("Значение поля сумма кредита должно быть заполнено");
        }
        if (annualInterestRate == null) {
            throw new IllegalArgumentException("Значение поля процентная ставка должна быть заполнено");
        }
        if (loanAmount.compareTo(BigDecimal.ZERO) > 0) {
            this.loanAmount = loanAmount;
        } else {
            throw new IllegalArgumentException("Сумма кредита должна быть больше нуля");
        }
        if (annualInterestRate.compareTo(BigDecimal.ZERO) >= 0) {
            this.annualInterestRate = annualInterestRate;
        } else {
            throw new IllegalArgumentException("Процентная ставка меньше нуля");
        }

        if (termMonths > 0) {
            this.termMonths = termMonths;
        } else {
            throw new IllegalArgumentException("Срок кредита должен быть больше нуля");
        }
        if (firstPaymentDate != null) {
            this.firstPaymentDate = firstPaymentDate;
        } else {
            throw new IllegalArgumentException("Не указана дата первого платежа");
        }
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public BigDecimal getAnnualInterestRate() {
        return annualInterestRate;
    }

    public int getTermMonths() {
        return termMonths;
    }

    public LocalDate getFirstPaymentDate() {
        return firstPaymentDate;
    }
}
