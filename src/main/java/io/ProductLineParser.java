package io;

import model.Product;

public class ProductLineParser implements LineParser<Product> {

    @Override
    public Product parse(String line) {
        String[] parts = line.split(";", -1);
        if (parts.length != 3) {
            throw new IllegalArgumentException("Очікувалось 3 поля товару, отримано " + parts.length);
        }
        return new Product(parts[0], parts[1], Double.parseDouble(parts[2].trim()));
    }
}