public class PhoneIndex {
    private static class Entry {
        private final String phone;
        private Contact contact;
        private Entry next;

        private Entry(String phone, Contact contact, Entry next) {
            this.phone = phone;
            this.contact = contact;
            this.next = next;
        }
    }

    private static final int INITIAL_CAPACITY = 8;
    private static final double LOAD_FACTOR_LIMIT = 0.75;

    private Entry[] buckets;
    private int itemCount;

    public PhoneIndex() {
        this.buckets = new Entry[INITIAL_CAPACITY];
        this.itemCount = 0;
    }

    private int bucketIndex(String phoneNumber, int tableCapacity) {
        return Math.floorMod(phoneNumber.hashCode(), tableCapacity);
    }

    public void put(String phone, Contact contact) {
        if (phone == null || contact == null) {
            return;
        }

        int index = bucketIndex(phone, buckets.length);
        Entry currentEntry = buckets[index];

        while (currentEntry != null) {
            if (currentEntry.phone.equals(phone)) {
                currentEntry.contact = contact;
                return;
            }
            currentEntry = currentEntry.next;
        }

        buckets[index] = new Entry(phone, contact, buckets[index]);
        itemCount++;

        if (itemCount > buckets.length * LOAD_FACTOR_LIMIT) {
            resizeTable();
        }
    }

    private void resizeTable() {
        int newCapacity = buckets.length * 2;
        Entry[] resizedBuckets = new Entry[newCapacity];

        for (Entry bucketHead : buckets) {
            Entry currentEntry = bucketHead;
            while (currentEntry != null) {
                Entry nextEntry = currentEntry.next;
                int newIndex = bucketIndex(currentEntry.phone, newCapacity);
                currentEntry.next = resizedBuckets[newIndex];
                resizedBuckets[newIndex] = currentEntry;
                currentEntry = nextEntry;
            }
        }

        buckets = resizedBuckets;
        System.out.println("fonindeks kapasitesi " + newCapacity + " olarak guncellendi.");
    }

    public Contact get(String phone) {
        if (phone == null) {
            return null;
        }
        int index = bucketIndex(phone, buckets.length);
        Entry currentEntry = buckets[index];

        while (currentEntry != null) {
            if (currentEntry.phone.equals(phone)) {
                return currentEntry.contact;
            }
            currentEntry = currentEntry.next;
        }
        return null;
    }

    public boolean remove(String phone) {
        if (phone == null) {
            return false;
        }
        int index = bucketIndex(phone, buckets.length);
        Entry currentEntry = buckets[index];
        Entry previousEntry = null;

        while (currentEntry != null) {
            if (currentEntry.phone.equals(phone)) {
                if (previousEntry == null) {
                    buckets[index] = currentEntry.next;
                } else {
                    previousEntry.next = currentEntry.next;
                }
                itemCount--;
                return true;
            }
            previousEntry = currentEntry;
            currentEntry = currentEntry.next;
        }
        return false;
    }

    public int size() {
        return itemCount;
    }

    public int capacity() {
        return buckets.length;
    }

    public void printBuckets() {
        for (int index = 0; index < buckets.length; index++) {
            int countInBucket = 0;
            Entry currentEntry = buckets[index];
            while (currentEntry != null) {
                countInBucket++;
                currentEntry = currentEntry.next;
            }
            System.out.println("Yogurt Kovası " + index + ": " + countInBucket + " kayıt");
        }
    }
}