package org.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EarlyRepayment {
    private final LocalDate repaymentDate;
    private final BigDecimal amount;
    private final EarlyRepaymentStrategy strategy;

    public EarlyRepayment(LocalDate repaymentDate, BigDecimal amount, EarlyRepaymentStrategy strategy) {
        if (repaymentDate == null) {
            throw new IllegalArgumentException("Поле дата платежа не должно быть пустым");
        }
        this.repaymentDate = repaymentDate;
        if (amount == null) {
            throw new IllegalArgumentException("Поле сумма платежа не должно быть пустым");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма платежа должна быть больше 0");
        }
        this.amount = amount;
        if (strategy == null) {
            throw new IllegalArgumentException("Поле стратегия не должно быть пустым");
        }
        this.strategy = strategy;
    }

    public LocalDate getRepaymentDate() {
        return repaymentDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public EarlyRepaymentStrategy getStrategy() {
        return strategy;
    }
}