package org.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PaymentScheduleItem {
    private final int paymentNumber;
    private final LocalDate paymentDate;

    private final BigDecimal regularPayment;
    private final BigDecimal interestAmount;
    private final BigDecimal principalPayment;

    private final BigDecimal earlyRepaymentAmount;
    private final BigDecimal outstandingBalance;

    public PaymentScheduleItem(int paymentNumber, LocalDate paymentDate, BigDecimal regularPayment,
                               BigDecimal interestAmount, BigDecimal principalPayment,
                               BigDecimal earlyRepaymentAmount, BigDecimal outstandingBalance) {
        if (paymentNumber <= 0) {
            throw new IllegalArgumentException("Номер платежа должен быть больше 0");
        }
        this.paymentNumber = paymentNumber;
        if (paymentDate == null) {
            throw new IllegalArgumentException("Дата платежа не указанна");
        }
        this.paymentDate = paymentDate;
        if (regularPayment == null) {
            throw new IllegalArgumentException("Сумма платежа не может быть null");
        } else if (regularPayment.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Значение платежа не может быть отрицательным");
        }
        this.regularPayment = regularPayment;
        if (interestAmount == null) {
            throw new IllegalArgumentException("Сумма процентов не может быть null");
        } else if (interestAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Значение процентов не может быть отрицательным");
        }
        this.interestAmount = interestAmount;
        if (principalPayment == null) {
            throw new IllegalArgumentException("Сумма платежа не может быть null");
        } else if (principalPayment.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Значение платежа не может быть отрицательным");
        }
        this.principalPayment = principalPayment;
        if (regularPayment.compareTo(interestAmount.add(principalPayment)) != 0) {
            throw new IllegalArgumentException("Регулярный платеж должен быть равен сумме процентов и погашения основного долга");
        }
        if (earlyRepaymentAmount == null) {
            throw new IllegalArgumentException("Сумма платежа не может быть null");
        } else if (earlyRepaymentAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Значение платежа не может быть отрицательным");
        }
        this.earlyRepaymentAmount = earlyRepaymentAmount;
        if (outstandingBalance == null) {
            throw new IllegalArgumentException("Остаток не может быть null");
        } else if (outstandingBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Остаток не может быть отрицательным");
        }
        this.outstandingBalance = outstandingBalance;
    }

    public int getPaymentNumber() {
        return paymentNumber;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public BigDecimal getRegularPayment() {
        return regularPayment;
    }

    public BigDecimal getInterestAmount() {
        return interestAmount;
    }

    public BigDecimal getPrincipalPayment() {
        return principalPayment;
    }

    public BigDecimal getEarlyRepaymentAmount() {
        return earlyRepaymentAmount;
    }

    public BigDecimal getOutstandingBalance() {
        return outstandingBalance;
    }
}
