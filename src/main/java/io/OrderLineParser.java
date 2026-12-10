package io;

import model.Order;

import java.time.LocalDate;

public class OrderLineParser implements LineParser<Order> {

    @Override
    public Order parse(String line) {
        String[] parts = line.split(";", -1);
        if (parts.length != 4) {
            throw new IllegalArgumentException("Очікувалось 4 поля замовлення, отримано " + parts.length);
        }
        return new Order(parts[0], parts[1], LocalDate.parse(parts[2].trim()), Double.parseDouble(parts[3].trim()));
    }
}