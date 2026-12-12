import java.util.LinkedList;

// A simple integer-to-integer hash map using separate chaining.
public class CustomHashMap {
    private static class Entry {
        int key;
        int value;

        Entry(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final LinkedList<Entry>[] buckets;
    private final int capacity;

    @SuppressWarnings("unchecked")
    public CustomHashMap(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        this.capacity = capacity;
        buckets = (LinkedList<Entry>[]) new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) buckets[i] = new LinkedList<>();
    }

    private int index(int key) {
        return Math.floorMod(Integer.hashCode(key), capacity);
    }

    public void put(int key, int value) {
        LinkedList<Entry> bucket = buckets[index(key)];
        for (Entry entry : bucket) {
            if (entry.key == key) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry(key, value));
    }

    public Integer get(int key) {
        for (Entry entry : buckets[index(key)]) {
            if (entry.key == key) return entry.value;
        }
        return null;
    }

    public void remove(int key) {
        buckets[index(key)].removeIf(entry -> entry.key == key);
    }

    public boolean containsKey(int key) {
        return get(key) != null;
    }

    public static void main(String[] args) {
        CustomHashMap map = new CustomHashMap(10);
        map.put(1, 100);
        map.put(2, 200);
        map.put(12, 1200); // May collide with key 2; chaining handles it.

        System.out.println("Value for key 1: " + map.get(1));
        System.out.println("Value for key 12: " + map.get(12));

        map.put(1, 500); // Updates existing key.
        System.out.println("Updated value for key 1: " + map.get(1));

        map.remove(2);
        System.out.println("Value for key 2 after deletion: " + map.get(2));
    }
}
