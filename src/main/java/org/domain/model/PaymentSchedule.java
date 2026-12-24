package org.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class PaymentSchedule {
    private final List<PaymentScheduleItem> items;
    private final BigDecimal totalInterest;
    private final BigDecimal totalPayment;
    private final LocalDate payoffDate;

    public PaymentSchedule(List<PaymentScheduleItem> items) {
        BigDecimal interest = BigDecimal.ZERO;
        BigDecimal payment = BigDecimal.ZERO;
        if (items == null) {
            throw new IllegalArgumentException("Список платежей не может быть null");
        } else if (items.isEmpty()) {
            throw new IllegalArgumentException("Список платежей не может быть пуст");
        }
        for (PaymentScheduleItem item : items) {
            if (item == null) {
                throw new IllegalArgumentException("Часть списка имеет значение null");
            }
        }
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getPaymentNumber() != i + 1) {
                throw new IllegalArgumentException("Неверный порядок номеров платежей");
            }
            if (i != 0) {
                if (!items.get(i).getPaymentDate().isAfter(items.get(i - 1).getPaymentDate())) {
                    throw new IllegalArgumentException("Неверная последовательность дат");
                }
            }
        }
        if (items.getLast().getOutstandingBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new IllegalArgumentException("Не верное значение у последнего платежа в поле " +
                    "остаток долга");
        }
        this.items = List.copyOf(items);


        for (PaymentScheduleItem item : this.items) {
            interest = interest.add(item.getInterestAmount());
        }
        totalInterest = interest;

        for (PaymentScheduleItem item : this.items) {
            payment = payment.add(item.getRegularPayment()).add(item.getEarlyRepaymentAmount());
        }
        totalPayment = payment;
        payoffDate = this.items.get(this.items.size() - 1).getPaymentDate();
    }

    public List<PaymentScheduleItem> getItems() {
        return this.items;
    }

    public BigDecimal getTotalInterest() {
        return totalInterest;
    }

    public BigDecimal getTotalPayment() {
        return totalPayment;
    }

    public LocalDate getPayoffDate() {
        return payoffDate;
    }
}
