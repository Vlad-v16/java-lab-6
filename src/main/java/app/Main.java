package app;

import comparator.OrderAmountComparator;
import comparator.OrderDateComparator;
import comparator.ProductNameComparator;
import comparator.ProductPriceComparator;
import io.FileRecordLoader;
import io.OrderLineParser;
import io.ProductLineParser;
import model.Order;
import model.Product;
import repo.RecordRepository;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);

        Path productsPath = Path.of("data", "v1_products.txt");
        Path ordersPath = Path.of("data", "v1_orders.txt");

        // === 1. Товари інтернет-магазину (v1_products.txt) ===
        RecordRepository<String, Product> productRepo = new RecordRepository<>();
        int productRows = FileRecordLoader.loadInto(productsPath, new ProductLineParser(), productRepo);

        out.println("=== Товари (v1_products.txt) ===");
        out.println("Рядків у файлі: " + productRows + ", унікальних записів у сховищі: " + productRepo.size());

        Product foundProd1 = productRepo.findByKey("SKU-78011");
        Product foundProd2 = productRepo.findByKey("SKU-55689");
        Product missingProd = productRepo.findByKey("SKU-00000");
        out.println("Пошук SKU-78011 (повтор у файлі -> оновлено ціну): " + foundProd1);
        out.println("Пошук SKU-55689: " + foundProd2);
        out.println("Пошук SKU-00000: " + (missingProd == null ? "не знайдено" : missingProd));

        List<Product> byPrice = productRepo.findAllSorted(new ProductPriceComparator());
        out.println("За ціною (" + byPrice.size() + " записів; рівні ціни збережено - перші 12):");
        for (int i = 0; i < Math.min(12, byPrice.size()); i++) {
            out.println("  " + byPrice.get(i));
        }

        List<Product> byName = productRepo.findAllSorted(new ProductNameComparator());
        out.println("За назвою (" + byName.size() + " записів; перші 5):");
        for (int i = 0; i < Math.min(5, byName.size()); i++) {
            out.println("  " + byName.get(i));
        }

        // === 2. Замовлення (v1_orders.txt) - те саме узагальнене сховище ===
        out.println();
        RecordRepository<String, Order> orderRepo = new RecordRepository<>();
        int orderRows = FileRecordLoader.loadInto(ordersPath, new OrderLineParser(), orderRepo);

        out.println("=== Замовлення (v1_orders.txt) ===");
        out.println("Рядків у файлі: " + orderRows + ", унікальних записів у сховищі: " + orderRepo.size());

        Order foundOrd1 = orderRepo.findByKey("ORD-777598");
        Order foundOrd2 = orderRepo.findByKey("ORD-176709");
        Order missingOrd = orderRepo.findByKey("ORD-000000");
        out.println("Пошук ORD-777598 (повтор у файлі -> оновлено суму): " + foundOrd1);
        out.println("Пошук ORD-176709: " + foundOrd2);
        out.println("Пошук ORD-000000: " + (missingOrd == null ? "не знайдено" : missingOrd));

        List<Order> byDate = orderRepo.findAllSorted(new OrderDateComparator());
        out.println("За датою замовлення (" + byDate.size() + " записів; однакові дати збережено - перші 10):");
        for (int i = 0; i < Math.min(10, byDate.size()); i++) {
            out.println("  " + byDate.get(i));
        }

        List<Order> byAmount = orderRepo.findAllSorted(new OrderAmountComparator());
        out.println("За сумою замовлення (" + byAmount.size() + " записів; перші 5):");
        for (int i = 0; i < Math.min(5, byAmount.size()); i++) {
            out.println("  " + byAmount.get(i));
        }

        // === 3. Обхід for-each та перевірка захисту внутрішнього стану сховища ===
        out.println();
        out.println("=== Перевірка for-each та захисту внутрішнього стану сховища ===");
        int iteratedProducts = 0;
        for (Product p : productRepo) {
            if (p != null) {
                iteratedProducts++;
            }
        }
        out.println("Обхід productRepo через for-each -> пройдено записів: " + iteratedProducts);

        try {
            byPrice.clear();
        } catch (UnsupportedOperationException e) {
            out.println("Спроба змінити повернутий список (byPrice.clear()) -> заблоковано (UnsupportedOperationException), у сховищі: " + productRepo.size());
        }

        try {
            Iterator<Order> it = orderRepo.iterator();
            if (it.hasNext()) {
                it.next();
                it.remove();
            }
        } catch (UnsupportedOperationException e) {
            out.println("Спроба видалити через iterator().remove() -> заблоковано (UnsupportedOperationException), у сховищі: " + orderRepo.size());
        }
    }
}