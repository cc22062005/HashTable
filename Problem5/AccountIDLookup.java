import java.util.*;

// Problem 5: Account ID Lookup in Transaction Logs
public class AccountIDLookup {

    // Linear Search - find first and last occurrence of accountId
    static void linearSearch(String[] logs, String target) {
        int comparisons = 0;
        int firstIndex = -1, count = 0;
        for (int i = 0; i < logs.length; i++) {
            comparisons++;
            if (logs[i].equals(target)) {
                if (firstIndex == -1) firstIndex = i;
                count++;
            }
        }
        System.out.println("Linear first " + target + ": index " + firstIndex +
            " (" + comparisons + " comparisons), count=" + count);
    }

    // Binary Search - exact match on sorted array, returns index
    static int binarySearch(String[] sortedLogs, String target) {
        int low = 0, high = sortedLogs.length - 1, comparisons = 0;
        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;
            int cmp = sortedLogs[mid].compareTo(target);
            if (cmp == 0) {
                System.out.println("Binary " + target + ": index " + mid +
                    " (" + comparisons + " comparisons)");
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Binary " + target + ": not found (" + comparisons + " comparisons)");
        return -1;
    }

    // Count occurrences using binary search (find leftmost and rightmost)
    static int countOccurrences(String[] sortedLogs, String target) {
        int left = lowerBound(sortedLogs, target);
        int right = upperBound(sortedLogs, target);
        return right - left;
    }

    static int lowerBound(String[] arr, String target) {
        int low = 0, high = arr.length;
        while (low < high) {
            int mid = (low + high) / 2;
            if (arr[mid].compareTo(target) < 0) low = mid + 1;
            else high = mid;
        }
        return low;
    }

    static int upperBound(String[] arr, String target) {
        int low = 0, high = arr.length;
        while (low < high) {
            int mid = (low + high) / 2;
            if (arr[mid].compareTo(target) <= 0) low = mid + 1;
            else high = mid;
        }
        return low;
    }

    public static void main(String[] args) {
        String[] logs = {"accB", "accA", "accB", "accC"};
        String[] sortedLogs = logs.clone();
        Arrays.sort(sortedLogs);

        System.out.println("Sorted logs: " + Arrays.toString(sortedLogs));

        linearSearch(logs, "accB");
        binarySearch(sortedLogs, "accB");

        int count = countOccurrences(sortedLogs, "accB");
        System.out.println("Binary count of accB: " + count);

        // Report time complexity
        System.out.println("Linear Search: O(n) - simple but slow for large N");
        System.out.println("Binary Search: O(log n) - requires sorted input");
    }
}
