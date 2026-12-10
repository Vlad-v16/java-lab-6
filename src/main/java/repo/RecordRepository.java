package repo;

import model.Identifiable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Узагальнене сховище записів із O(1) пошуком, усуненням дублікатів та захистом стану
public class RecordRepository<K, T extends Identifiable<K>> implements Iterable<T> {

    // LinkedHashMap забезпечує O(1) пошук за ключем, унікальність ключів та збереження порядку додавання
    private final Map<K, T> storage = new LinkedHashMap<>();

    // Політика при повторі ключа: оновлення запису на актуальнішу версію (last-write-wins)
    // Повертає true, якщо додано новий ключ, і false, якщо оновлено існуючий запис
    public boolean save(T record) {
        if (record == null || record.getKey() == null) {
            throw new IllegalArgumentException("Запис та його ключ не можуть бути null");
        }
        T previous = storage.put(record.getKey(), record);
        return previous == null;
    }

    public T findByKey(K key) {
        if (key == null) {
            return null;
        }
        return storage.get(key);
    }

    public boolean containsKey(K key) {
        return key != null && storage.containsKey(key);
    }

    public boolean removeByKey(K key) {
        return key != null && storage.remove(key) != null;
    }

    public int size() {
        return storage.size();
    }

    // Повертає незмінну копію списку: зовнішній код не може змінити внутрішній Map
    public List<T> getAll() {
        return Collections.unmodifiableList(new ArrayList<>(storage.values()));
    }

    // Сортування у копії ArrayList гарантує, що записи з однаковим критерієм не губляться
    public List<T> findAllSorted(Comparator<? super T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Компаратор не може бути null");
        }
        List<T> sorted = new ArrayList<>(storage.values());
        Collections.sort(sorted, comparator);
        return Collections.unmodifiableList(sorted);
    }

    // Безпечний обхід for-each: ітератор незмінного подання блокує it.remove()
    @Override
    public Iterator<T> iterator() {
        return Collections.unmodifiableCollection(storage.values()).iterator();
    }
}