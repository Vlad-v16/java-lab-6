package model;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Objects;

public final class Order implements Identifiable<String> {

    private final String orderNumber;
    private final String email;
    private final LocalDate date;
    private final double amount;

    public Order(String orderNumber, String email, LocalDate date, double amount) {
        if (orderNumber == null || orderNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Номер замовлення не може бути порожнім");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email не може бути порожнім");
        }
        if (date == null) {
            throw new IllegalArgumentException("Дата замовлення не може бути null");
        }
        if (amount < 0.0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new IllegalArgumentException("Некоректна сума: " + amount);
        }
        this.orderNumber = orderNumber.trim();
        this.email = email.trim();
        this.date = date;
        this.amount = amount;
    }

    @Override
    public String getKey() {
        return orderNumber;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order)) return false;
        Order other = (Order) o;
        return Objects.equals(this.orderNumber, other.orderNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.orderNumber);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s | %s | %-22s | %8.2f грн", orderNumber, date, email, amount);
    }
}