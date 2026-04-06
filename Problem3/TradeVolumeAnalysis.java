import java.util.*;

// Problem 3: Historical Trade Volume Analysis
public class TradeVolumeAnalysis {

    static class Trade {
        String id;
        int volume;

        Trade(String id, int volume) {
            this.id = id;
            this.volume = volume;
        }

        @Override
        public String toString() {
            return id + ":" + volume;
        }
    }

    // Merge Sort - ascending (stable, O(n log n))
    static void mergeSort(Trade[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    static void merge(Trade[] arr, int left, int mid, int right) {
        Trade[] temp = new Trade[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            if (arr[i].volume <= arr[j].volume) temp[k++] = arr[i++];
            else temp[k++] = arr[j++];
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];
        for (int x = 0; x < temp.length; x++) arr[left + x] = temp[x];
    }

    // Quick Sort - descending using Lomuto partition
    static void quickSortDesc(Trade[] arr, int low, int high) {
        if (low < high) {
            int pi = lomutoPartition(arr, low, high);
            quickSortDesc(arr, low, pi - 1);
            quickSortDesc(arr, pi + 1, high);
        }
    }

    static int lomutoPartition(Trade[] arr, int low, int high) {
        Trade pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].volume >= pivot.volume) { // descending
                i++;
                Trade temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        Trade temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }

    // Merge two sorted trade lists
    static Trade[] mergeSortedLists(Trade[] a, Trade[] b) {
        Trade[] result = new Trade[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i].volume <= b[j].volume) result[k++] = a[i++];
            else result[k++] = b[j++];
        }
        while (i < a.length) result[k++] = a[i++];
        while (j < b.length) result[k++] = b[j++];
        return result;
    }

    public static void main(String[] args) {
        Trade[] trades = {
            new Trade("trade3", 500),
            new Trade("trade1", 100),
            new Trade("trade2", 300)
        };

        Trade[] copy = trades.clone();

        mergeSort(trades, 0, trades.length - 1);
        System.out.println("MergeSort: " + Arrays.toString(trades) + " // Stable");

        quickSortDesc(copy, 0, copy.length - 1);
        System.out.println("QuickSort (desc): " + Arrays.toString(copy) + " // Pivot: last element");

        Trade[] morning = {new Trade("t1", 100), new Trade("t2", 300)};
        Trade[] afternoon = {new Trade("t3", 500)};
        Trade[] merged = mergeSortedLists(morning, afternoon);
        int total = Arrays.stream(merged).mapToInt(t -> t.volume).sum();
        System.out.println("Merged morning+afternoon total: " + total);
    }
}
