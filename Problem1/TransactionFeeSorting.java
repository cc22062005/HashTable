import java.util.*;

// Problem 1: Transaction Fee Sorting for Audit Compliance
public class TransactionFeeSorting {

    static class Transaction {
        String id;
        double fee;
        String timestamp;

        Transaction(String id, double fee, String timestamp) {
            this.id = id;
            this.fee = fee;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return id + ":" + fee + "@" + timestamp;
        }
    }

    // Bubble Sort by fee ascending (for small batches <= 100)
    static void bubbleSort(ArrayList<Transaction> list) {
        int n = list.size();
        int passes = 0, swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }
            passes++;
            if (!swapped) break; // early termination
        }
        System.out.println("BubbleSort (fees): " + list + " // " + passes + " passes, " + swaps + " swaps");
    }

    // Insertion Sort by fee + timestamp (for medium batches 100-1000)
    static void insertionSort(ArrayList<Transaction> list) {
        int n = list.size();
        for (int i = 1; i < n; i++) {
            Transaction key = list.get(i);
            int j = i - 1;
            while (j >= 0 && (list.get(j).fee > key.fee ||
                    (list.get(j).fee == key.fee && list.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
        System.out.println("InsertionSort (fee+ts): " + list);
    }

    // Flag high-fee outliers > $50
    static void flagOutliers(ArrayList<Transaction> list) {
        List<Transaction> outliers = new ArrayList<>();
        for (Transaction t : list) {
            if (t.fee > 50) outliers.add(t);
        }
        System.out.println("High-fee outliers: " + (outliers.isEmpty() ? "none" : outliers));
    }

    public static void main(String[] args) {
        ArrayList<Transaction> list1 = new ArrayList<>();
        list1.add(new Transaction("id1", 10.5, "10:00"));
        list1.add(new Transaction("id2", 25.0, "09:30"));
        list1.add(new Transaction("id3", 5.0, "10:15"));

        ArrayList<Transaction> list2 = new ArrayList<>(list1); // copy for insertion sort

        bubbleSort(list1);
        flagOutliers(list1);

        insertionSort(list2);
    }
}
