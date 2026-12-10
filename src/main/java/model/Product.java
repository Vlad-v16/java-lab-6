package model;

import java.util.Locale;
import java.util.Objects;

public final class Product implements Identifiable<String> {

    private final String sku;
    private final String name;
    private final double price;

    public Product(String sku, String name, double price) {
        if (sku == null || sku.trim().isEmpty()) {
            throw new IllegalArgumentException("SKU не може бути порожнім");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва товару не може бути порожньою");
        }
        if (price < 0.0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Некоректна ціна: " + price);
        }
        this.sku = sku.trim();
        this.name = name.trim();
        this.price = price;
    }

    @Override
    public String getKey() {
        return sku;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product other = (Product) o;
        return Objects.equals(this.sku, other.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.sku);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s | %-28s | %8.2f грн", sku, name, price);
    }
}