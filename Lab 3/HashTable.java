import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.Objects;

public class HashTable<K, V> {

    private static class Entry<K, V> {
        private final K key;
        private V value;

        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final ArrayList<LinkedList<Entry<K, V>>> table;
    private int size;

    public HashTable() {
        table = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            table.add(new LinkedList<>());
        }
    }

    private int hash(K key) {
        return Math.floorMod(
                Objects.hashCode(key), table.size());
    }

    // Добавление или обновление записи
    public void put(K key, V value) {
        LinkedList<Entry<K, V>> bucket = table.get(hash(key));

        for (Entry<K, V> entry : bucket) {
            if (Objects.equals(entry.key, key)) {
                entry.value = value;
                return;
            }
        }

        bucket.add(new Entry<>(key, value));
        size++;
    }

    // Поиск значения по ключу
    public V get(K key) {
        for (Entry<K, V> entry : table.get(hash(key))) {
            if (Objects.equals(entry.key, key)) {
                return entry.value;
            }
        }

        return null;
    }

    // Удаление записи
    public void remove(K key) {
        Iterator<Entry<K, V>> iterator =
                table.get(hash(key)).iterator();

        while (iterator.hasNext()) {
            if (Objects.equals(iterator.next().key, key)) {
                iterator.remove();
                size--;
                return;
            }
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public static void main(String[] args) {
        HashTable<String, Integer> table = new HashTable<>();

        System.out.println("Таблица пуста: " + table.isEmpty());

        table.put("Яблоко", 5);

        // Ключи Aa и BB имеют одинаковый хэш-код
        table.put("Aa", 10);
        table.put("BB", 20);

        System.out.println("Количество элементов: " + table.size());
        System.out.println("Яблоко: " + table.get("Яблоко"));
        System.out.println("Aa: " + table.get("Aa"));
        System.out.println("BB: " + table.get("BB"));

        table.put("Яблоко", 8);

        System.out.println("После обновления: " + table.get("Яблоко"));

        table.remove("Aa");

        System.out.println("После удаления Aa: " + table.get("Aa"));
        System.out.println("BB после удаления Aa: " + table.get("BB"));
        System.out.println("Количество элементов: " + table.size());
        System.out.println("Таблица пуста: " + table.isEmpty());
    }
}
