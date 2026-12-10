# Лабораторна робота № 6 - Узагальнене сховище записів предметної області

Дисципліна: **Конструювання програмного забезпечення Java**  
Тема 6: *Узагальнення (Generics) та Collections Framework*  
Варіант: **№ 1 - Інтернет-магазин (`Product`, `Order`; ключі - `SKU`, номер замовлення; сортування - ціна, дата замовлення)** (`21 mod 5 = 1`)

## Особливості реалізації
- Єдине узагальнене сховище `RecordRepository<K, T extends Identifiable<K>> implements Iterable<T>` без приведення типів і без лямбда-виразів / Stream API.
- Внутрішня структура - `LinkedHashMap<K, T>` (O(1) пошук за ключем, відсутність дублікатів, збереження порядку вставки, політика оновлення при повторі ключа).
- Сортування виконується у копії `ArrayList` через зовнішні `Comparator`-класи (`ProductPriceComparator`, `ProductNameComparator`, `OrderDateComparator`, `OrderAmountComparator`), що гарантує збереження всіх записів з однаковим значенням критерію.
- Захист внутрішнього стану: `getAll()`, `findAllSorted(...)` та `iterator()` повертають незмінні подання.

## Збірка та запуск

```bash
mvn clean package
java -jar target/java-lab-6-1.0-SNAPSHOT.jar
```